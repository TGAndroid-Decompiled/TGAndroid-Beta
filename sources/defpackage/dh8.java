package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveSecureValue;
import org.telegram.ui.ActionBar.e;
public final class dh8 {
    public final TLRPC.SecureValueType a;
    public final boolean b;
    public final int c;
    public final wh8 d;

    public dh8(wh8 wh8Var, TLRPC.SecureValueType secureValueType, boolean z, int i) {
        this.d = wh8Var;
        this.a = secureValueType;
        this.b = z;
        this.c = i;
    }

    public static TLRPC.InputSecureFile a(tga tgaVar) {
        if (tgaVar.d != null) {
            TLRPC.TL_inputSecureFileUploaded tL_inputSecureFileUploaded = new TLRPC.TL_inputSecureFileUploaded();
            TLRPC.TL_inputFile tL_inputFile = tgaVar.d;
            tL_inputSecureFileUploaded.id = tL_inputFile.id;
            tL_inputSecureFileUploaded.parts = tL_inputFile.parts;
            tL_inputSecureFileUploaded.md5_checksum = tL_inputFile.md5_checksum;
            tL_inputSecureFileUploaded.file_hash = tgaVar.f;
            tL_inputSecureFileUploaded.secret = tgaVar.e;
            return tL_inputSecureFileUploaded;
        }
        TLRPC.TL_inputSecureFile tL_inputSecureFile = new TLRPC.TL_inputSecureFile();
        TLRPC.TL_secureFile tL_secureFile = tgaVar.b;
        tL_inputSecureFile.id = tL_secureFile.id;
        tL_inputSecureFile.access_hash = tL_secureFile.access_hash;
        return tL_inputSecureFile;
    }

    public static void b(tga tgaVar, TLRPC.TL_secureFile tL_secureFile) {
        ok4.I(hwc.w0);
        File L = ok4.L(tgaVar);
        ok4.I(hwc.w0);
        File L2 = ok4.L(tL_secureFile);
        L.renameTo(L2);
        wz5.z().P(tgaVar.b.dc_id + "_" + tgaVar.b.id, tL_secureFile.dc_id + "_" + tL_secureFile.id, null);
    }

    public final void c(TLRPC.TL_secureRequiredType tL_secureRequiredType, String str, String str2, TLRPC.TL_secureRequiredType tL_secureRequiredType2, String str3, ArrayList arrayList, tga tgaVar, ArrayList arrayList2, tga tgaVar2, tga tgaVar3, Runnable runnable, ct4 ct4Var) {
        TLRPC.TL_inputSecureValue tL_inputSecureValue;
        TLRPC.TL_securePlainPhone tL_securePlainPhone;
        TLRPC.TL_inputSecureValue tL_inputSecureValue2;
        int i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        wh8 wh8Var = this.d;
        if (!isEmpty) {
            tL_inputSecureValue = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue.type = tL_secureRequiredType.type;
            tL_inputSecureValue.flags |= 1;
            rq2 l1 = wh8Var.l1(cn.k1(str2));
            TLRPC.TL_secureData tL_secureData = new TLRPC.TL_secureData();
            tL_inputSecureValue.data = tL_secureData;
            tL_secureData.data = (byte[]) l1.d;
            tL_secureData.data_hash = (byte[]) l1.e;
            tL_secureData.secret = (byte[]) l1.b;
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.SecureValueType secureValueType = this.a;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
                TLRPC.TL_securePlainEmail tL_securePlainEmail = new TLRPC.TL_securePlainEmail();
                tL_securePlainEmail.email = str;
                tL_securePlainPhone = tL_securePlainEmail;
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
                TLRPC.TL_securePlainPhone tL_securePlainPhone2 = new TLRPC.TL_securePlainPhone();
                tL_securePlainPhone2.phone = str;
                tL_securePlainPhone = tL_securePlainPhone2;
            } else {
                return;
            }
            TLRPC.TL_inputSecureValue tL_inputSecureValue3 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue3.type = tL_secureRequiredType.type;
            tL_inputSecureValue3.flags |= 32;
            tL_inputSecureValue3.plain_data = tL_securePlainPhone;
            tL_inputSecureValue = tL_inputSecureValue3;
        } else {
            tL_inputSecureValue = null;
        }
        boolean z = this.b;
        if (!z && tL_inputSecureValue == null) {
            if (ct4Var != null) {
                ct4Var.g0(null, null);
                return;
            }
            return;
        }
        if (tL_secureRequiredType2 != null) {
            TLRPC.TL_inputSecureValue tL_inputSecureValue4 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue4.type = tL_secureRequiredType2.type;
            if (!TextUtils.isEmpty(str3)) {
                tL_inputSecureValue4.flags |= 1;
                rq2 l12 = wh8Var.l1(cn.k1(str3));
                TLRPC.TL_secureData tL_secureData2 = new TLRPC.TL_secureData();
                tL_inputSecureValue4.data = tL_secureData2;
                tL_secureData2.data = (byte[]) l12.d;
                tL_secureData2.data_hash = (byte[]) l12.e;
                tL_secureData2.secret = (byte[]) l12.b;
            }
            if (tgaVar2 != null) {
                tL_inputSecureValue4.front_side = a(tgaVar2);
                tL_inputSecureValue4.flags |= 2;
            }
            if (tgaVar3 != null) {
                tL_inputSecureValue4.reverse_side = a(tgaVar3);
                tL_inputSecureValue4.flags |= 4;
            }
            if (tgaVar != null) {
                tL_inputSecureValue4.selfie = a(tgaVar);
                tL_inputSecureValue4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputSecureValue4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_inputSecureValue4.translation.add(a((tga) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputSecureValue4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    tL_inputSecureValue4.files.add(a((tga) arrayList.get(i3)));
                }
            }
            if (z) {
                tL_inputSecureValue = tL_inputSecureValue4;
            } else {
                tL_inputSecureValue2 = tL_inputSecureValue4;
                TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue = new TLMethod_account_saveSecureValue();
                tLMethod_account_saveSecureValue.value = tL_inputSecureValue;
                tLMethod_account_saveSecureValue.secure_secret_id = wh8Var.f1;
                i = ((e) wh8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_saveSecureValue, new ch8(this, ct4Var, str, tLMethod_account_saveSecureValue, tL_secureRequiredType2, tL_secureRequiredType, arrayList, tgaVar, tgaVar2, tgaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
            }
        }
        tL_inputSecureValue2 = null;
        TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue2 = new TLMethod_account_saveSecureValue();
        tLMethod_account_saveSecureValue2.value = tL_inputSecureValue;
        tLMethod_account_saveSecureValue2.secure_secret_id = wh8Var.f1;
        i = ((e) wh8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_saveSecureValue2, new ch8(this, ct4Var, str, tLMethod_account_saveSecureValue2, tL_secureRequiredType2, tL_secureRequiredType, arrayList, tgaVar, tgaVar2, tgaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
    }
}
