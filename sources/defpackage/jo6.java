package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jo6 implements RequestDelegate {
    public final byte a;
    public final oo6 b;

    public jo6(oo6 oo6Var, byte b) {
        this.a = b;
        this.b = oo6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final oo6 oo6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        b03 b03Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oo6 oo6Var2 = oo6Var;
                        switch (b2) {
                            case 0:
                                mo6 mo6Var = oo6Var2.a;
                                HashMap hashMap = oo6Var2.M;
                                ArrayList arrayList = oo6Var2.K;
                                HashMap hashMap2 = oo6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    r8d r8dVar = (r8d) tLObject2;
                                    for (int i2 = 0; i2 < r8dVar.countries.size(); i2++) {
                                        t8d t8dVar = r8dVar.countries.get(i2);
                                        for (int i3 = 0; i3 < t8dVar.country_codes.size(); i3++) {
                                            u8d u8dVar = t8dVar.country_codes.get(i3);
                                            if (u8dVar != null) {
                                                ?? obj = new Object();
                                                String str = t8dVar.name;
                                                obj.a = str;
                                                String str2 = t8dVar.default_name;
                                                obj.b = str2;
                                                if (str == null && str2 != null) {
                                                    obj.a = str2;
                                                }
                                                obj.c = u8dVar.country_code;
                                                obj.d = t8dVar.iso2;
                                                arrayList.add(obj);
                                                List list = (List) hashMap2.get(u8dVar.country_code);
                                                if (list == null) {
                                                    String str3 = u8dVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(obj);
                                                if (u8dVar.patterns.size() > 0) {
                                                    hashMap.put(u8dVar.country_code, u8dVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    po6 po6Var = oo6Var2.m0;
                                    if (po6Var.J == 2) {
                                        i = ((e) po6Var).currentAccount;
                                        String i4 = sf8.i(b6f.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        b03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = gj7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = mq1.n(1, list2);
                                                        if (string != null) {
                                                            b03Var = (b03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    b03 b03Var2 = (b03) obj2;
                                                                    if (Objects.equals(b03Var2.d, string)) {
                                                                        b03Var = b03Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            b03Var = (b03) n;
                                                        }
                                                    } else {
                                                        b03Var = (b03) list2.get(0);
                                                    }
                                                    if (b03Var != null) {
                                                        mo6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                mo6Var.setText(i4.substring(0, 1));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                oo6Var2.Q = false;
                                po6 po6Var2 = oo6Var2.m0;
                                po6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    p3d p3dVar = (p3d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                                    p3dVar.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    po6Var2.a2(6, true, bundle, false);
                                    return;
                                }
                                po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        b03 b03Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oo6 oo6Var2 = oo6Var;
                        switch (b2) {
                            case 0:
                                mo6 mo6Var = oo6Var2.a;
                                HashMap hashMap = oo6Var2.M;
                                ArrayList arrayList = oo6Var2.K;
                                HashMap hashMap2 = oo6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    r8d r8dVar = (r8d) tLObject2;
                                    for (int i2 = 0; i2 < r8dVar.countries.size(); i2++) {
                                        t8d t8dVar = r8dVar.countries.get(i2);
                                        for (int i3 = 0; i3 < t8dVar.country_codes.size(); i3++) {
                                            u8d u8dVar = t8dVar.country_codes.get(i3);
                                            if (u8dVar != null) {
                                                ?? obj = new Object();
                                                String str = t8dVar.name;
                                                obj.a = str;
                                                String str2 = t8dVar.default_name;
                                                obj.b = str2;
                                                if (str == null && str2 != null) {
                                                    obj.a = str2;
                                                }
                                                obj.c = u8dVar.country_code;
                                                obj.d = t8dVar.iso2;
                                                arrayList.add(obj);
                                                List list = (List) hashMap2.get(u8dVar.country_code);
                                                if (list == null) {
                                                    String str3 = u8dVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(obj);
                                                if (u8dVar.patterns.size() > 0) {
                                                    hashMap.put(u8dVar.country_code, u8dVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    po6 po6Var = oo6Var2.m0;
                                    if (po6Var.J == 2) {
                                        i = ((e) po6Var).currentAccount;
                                        String i4 = sf8.i(b6f.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        b03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = gj7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = mq1.n(1, list2);
                                                        if (string != null) {
                                                            b03Var = (b03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    b03 b03Var2 = (b03) obj2;
                                                                    if (Objects.equals(b03Var2.d, string)) {
                                                                        b03Var = b03Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            b03Var = (b03) n;
                                                        }
                                                    } else {
                                                        b03Var = (b03) list2.get(0);
                                                    }
                                                    if (b03Var != null) {
                                                        mo6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                mo6Var.setText(i4.substring(0, 1));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                oo6Var2.Q = false;
                                po6 po6Var2 = oo6Var2.m0;
                                po6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    p3d p3dVar = (p3d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                                    p3dVar.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    po6Var2.a2(6, true, bundle, false);
                                    return;
                                }
                                po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
