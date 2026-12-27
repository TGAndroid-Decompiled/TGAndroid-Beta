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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ru6 implements RequestDelegate {
    public final byte a;
    public final wu6 b;

    public ru6(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        w23 w23Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wu6 wu6Var2 = wu6Var;
                        switch (b2) {
                            case 0:
                                uu6 uu6Var = wu6Var2.a;
                                HashMap hashMap = wu6Var2.M;
                                ArrayList arrayList = wu6Var2.K;
                                HashMap hashMap2 = wu6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    ckc ckcVar = (ckc) tLObject2;
                                    for (int i2 = 0; i2 < ckcVar.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = ckcVar.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                ?? obj = new Object();
                                                String str = tL_help_country.name;
                                                obj.a = str;
                                                String str2 = tL_help_country.default_name;
                                                obj.b = str2;
                                                if (str == null && str2 != null) {
                                                    obj.a = str2;
                                                }
                                                obj.c = tL_help_countryCode.country_code;
                                                obj.d = tL_help_country.iso2;
                                                arrayList.add(obj);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(obj);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    xu6 xu6Var = wu6Var2.m0;
                                    if (xu6Var.J == 2) {
                                        i = ((e) xu6Var).currentAccount;
                                        String i4 = wn8.i(mfe.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        w23Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = kq7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = xr1.n(1, list2);
                                                        if (string != null) {
                                                            w23Var = (w23) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    w23 w23Var2 = (w23) obj2;
                                                                    if (Objects.equals(w23Var2.d, string)) {
                                                                        w23Var = w23Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            w23Var = (w23) n;
                                                        }
                                                    } else {
                                                        w23Var = (w23) list2.get(0);
                                                    }
                                                    if (w23Var != null) {
                                                        uu6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                uu6Var.setText(i4.substring(0, 1));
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
                                wu6Var2.Q = false;
                                xu6 xu6Var2 = wu6Var2.m0;
                                xu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    xu6Var2.a2(6, true, bundle, false);
                                    return;
                                }
                                xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        w23 w23Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wu6 wu6Var2 = wu6Var;
                        switch (b2) {
                            case 0:
                                uu6 uu6Var = wu6Var2.a;
                                HashMap hashMap = wu6Var2.M;
                                ArrayList arrayList = wu6Var2.K;
                                HashMap hashMap2 = wu6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    ckc ckcVar = (ckc) tLObject2;
                                    for (int i2 = 0; i2 < ckcVar.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = ckcVar.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                ?? obj = new Object();
                                                String str = tL_help_country.name;
                                                obj.a = str;
                                                String str2 = tL_help_country.default_name;
                                                obj.b = str2;
                                                if (str == null && str2 != null) {
                                                    obj.a = str2;
                                                }
                                                obj.c = tL_help_countryCode.country_code;
                                                obj.d = tL_help_country.iso2;
                                                arrayList.add(obj);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(obj);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    xu6 xu6Var = wu6Var2.m0;
                                    if (xu6Var.J == 2) {
                                        i = ((e) xu6Var).currentAccount;
                                        String i4 = wn8.i(mfe.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        w23Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = kq7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = xr1.n(1, list2);
                                                        if (string != null) {
                                                            w23Var = (w23) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    w23 w23Var2 = (w23) obj2;
                                                                    if (Objects.equals(w23Var2.d, string)) {
                                                                        w23Var = w23Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            w23Var = (w23) n;
                                                        }
                                                    } else {
                                                        w23Var = (w23) list2.get(0);
                                                    }
                                                    if (w23Var != null) {
                                                        uu6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                uu6Var.setText(i4.substring(0, 1));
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
                                wu6Var2.Q = false;
                                xu6 xu6Var2 = wu6Var2.m0;
                                xu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(xu6Var2.getParentActivity(), qo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    xu6Var2.a2(6, true, bundle, false);
                                    return;
                                }
                                xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
