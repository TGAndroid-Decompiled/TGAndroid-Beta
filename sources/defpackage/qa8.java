package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveSecureValue;
import org.telegram.ui.ActionBar.e;
public final class qa8 {
    public final TLRPC.SecureValueType a;
    public final boolean b;
    public final int c;
    public final jb8 d;

    public qa8(jb8 jb8Var, TLRPC.SecureValueType secureValueType, boolean z, int i) {
        this.d = jb8Var;
        this.a = secureValueType;
        this.b = z;
        this.c = i;
    }

    public static TLRPC.InputSecureFile a(i9a i9aVar) {
        if (i9aVar.d != null) {
            TLRPC.TL_inputSecureFileUploaded tL_inputSecureFileUploaded = new TLRPC.TL_inputSecureFileUploaded();
            TLRPC.TL_inputFile tL_inputFile = i9aVar.d;
            tL_inputSecureFileUploaded.id = tL_inputFile.id;
            tL_inputSecureFileUploaded.parts = tL_inputFile.parts;
            tL_inputSecureFileUploaded.md5_checksum = tL_inputFile.md5_checksum;
            tL_inputSecureFileUploaded.file_hash = i9aVar.f;
            tL_inputSecureFileUploaded.secret = i9aVar.e;
            return tL_inputSecureFileUploaded;
        }
        TLRPC.TL_inputSecureFile tL_inputSecureFile = new TLRPC.TL_inputSecureFile();
        TLRPC.TL_secureFile tL_secureFile = i9aVar.b;
        tL_inputSecureFile.id = tL_secureFile.id;
        tL_inputSecureFile.access_hash = tL_secureFile.access_hash;
        return tL_inputSecureFile;
    }

    public static void b(i9a i9aVar, TLRPC.TL_secureFile tL_secureFile) {
        uf4.I(znc.t0);
        File L = uf4.L(i9aVar);
        uf4.I(znc.t0);
        File L2 = uf4.L(tL_secureFile);
        L.renameTo(L2);
        fu5.z().P(i9aVar.b.dc_id + "_" + i9aVar.b.id, tL_secureFile.dc_id + "_" + tL_secureFile.id, null);
    }

    public final void c(TLRPC.TL_secureRequiredType tL_secureRequiredType, String str, String str2, TLRPC.TL_secureRequiredType tL_secureRequiredType2, String str3, ArrayList arrayList, i9a i9aVar, ArrayList arrayList2, i9a i9aVar2, i9a i9aVar3, Runnable runnable, xq4 xq4Var) {
        TLRPC.TL_inputSecureValue tL_inputSecureValue;
        TLRPC.TL_securePlainPhone tL_securePlainPhone;
        TLRPC.TL_inputSecureValue tL_inputSecureValue2;
        int i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        jb8 jb8Var = this.d;
        if (!isEmpty) {
            tL_inputSecureValue = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue.type = tL_secureRequiredType.type;
            tL_inputSecureValue.flags |= 1;
            ko2 e1 = jb8Var.e1(bm.k1(str2));
            TLRPC.TL_secureData tL_secureData = new TLRPC.TL_secureData();
            tL_inputSecureValue.data = tL_secureData;
            tL_secureData.data = (byte[]) e1.d;
            tL_secureData.data_hash = (byte[]) e1.e;
            tL_secureData.secret = (byte[]) e1.b;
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
            if (xq4Var != null) {
                xq4Var.j0(null, null);
                return;
            }
            return;
        }
        if (tL_secureRequiredType2 != null) {
            TLRPC.TL_inputSecureValue tL_inputSecureValue4 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue4.type = tL_secureRequiredType2.type;
            if (!TextUtils.isEmpty(str3)) {
                tL_inputSecureValue4.flags |= 1;
                ko2 e12 = jb8Var.e1(bm.k1(str3));
                TLRPC.TL_secureData tL_secureData2 = new TLRPC.TL_secureData();
                tL_inputSecureValue4.data = tL_secureData2;
                tL_secureData2.data = (byte[]) e12.d;
                tL_secureData2.data_hash = (byte[]) e12.e;
                tL_secureData2.secret = (byte[]) e12.b;
            }
            if (i9aVar2 != null) {
                tL_inputSecureValue4.front_side = a(i9aVar2);
                tL_inputSecureValue4.flags |= 2;
            }
            if (i9aVar3 != null) {
                tL_inputSecureValue4.reverse_side = a(i9aVar3);
                tL_inputSecureValue4.flags |= 4;
            }
            if (i9aVar != null) {
                tL_inputSecureValue4.selfie = a(i9aVar);
                tL_inputSecureValue4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputSecureValue4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_inputSecureValue4.translation.add(a((i9a) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputSecureValue4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    tL_inputSecureValue4.files.add(a((i9a) arrayList.get(i3)));
                }
            }
            if (z) {
                tL_inputSecureValue = tL_inputSecureValue4;
            } else {
                tL_inputSecureValue2 = tL_inputSecureValue4;
                TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue = new TLMethod_account_saveSecureValue();
                tLMethod_account_saveSecureValue.value = tL_inputSecureValue;
                tLMethod_account_saveSecureValue.secure_secret_id = jb8Var.c1;
                i = ((e) jb8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_saveSecureValue, new pa8(this, xq4Var, str, tLMethod_account_saveSecureValue, tL_secureRequiredType2, tL_secureRequiredType, arrayList, i9aVar, i9aVar2, i9aVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
            }
        }
        tL_inputSecureValue2 = null;
        TLMethod_account_saveSecureValue tLMethod_account_saveSecureValue2 = new TLMethod_account_saveSecureValue();
        tLMethod_account_saveSecureValue2.value = tL_inputSecureValue;
        tLMethod_account_saveSecureValue2.secure_secret_id = jb8Var.c1;
        i = ((e) jb8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_saveSecureValue2, new pa8(this, xq4Var, str, tLMethod_account_saveSecureValue2, tL_secureRequiredType2, tL_secureRequiredType, arrayList, i9aVar, i9aVar2, i9aVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
    }
}
