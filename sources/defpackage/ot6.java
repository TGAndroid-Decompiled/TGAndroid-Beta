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
public final class ot6 implements RequestDelegate {
    public final byte a;
    public final tt6 b;

    public ot6(tt6 tt6Var, byte b) {
        this.a = b;
        this.b = tt6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tt6 tt6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        c23 c23Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tt6 tt6Var2 = tt6Var;
                        switch (b2) {
                            case 0:
                                rt6 rt6Var = tt6Var2.a;
                                HashMap hashMap = tt6Var2.M;
                                ArrayList arrayList = tt6Var2.K;
                                HashMap hashMap2 = tt6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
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
                                    ut6 ut6Var = tt6Var2.k0;
                                    if (ut6Var.J == 2) {
                                        i = ((e) ut6Var).currentAccount;
                                        String i4 = om8.i(ztc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        c23Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ep7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = fr1.n(1, list2);
                                                        if (string != null) {
                                                            c23Var = (c23) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    c23 c23Var2 = (c23) obj2;
                                                                    if (Objects.equals(c23Var2.d, string)) {
                                                                        c23Var = c23Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c23Var = (c23) n;
                                                        }
                                                    } else {
                                                        c23Var = (c23) list2.get(0);
                                                    }
                                                    if (c23Var != null) {
                                                        rt6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                rt6Var.setText(i4.substring(0, 1));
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
                                tt6Var2.Q = false;
                                ut6 ut6Var2 = tt6Var2.k0;
                                ut6Var2.T1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    ut6Var2.S1(6, true, bundle, false);
                                    return;
                                }
                                ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        c23 c23Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tt6 tt6Var2 = tt6Var;
                        switch (b2) {
                            case 0:
                                rt6 rt6Var = tt6Var2.a;
                                HashMap hashMap = tt6Var2.M;
                                ArrayList arrayList = tt6Var2.K;
                                HashMap hashMap2 = tt6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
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
                                    ut6 ut6Var = tt6Var2.k0;
                                    if (ut6Var.J == 2) {
                                        i = ((e) ut6Var).currentAccount;
                                        String i4 = om8.i(ztc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        c23Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ep7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = fr1.n(1, list2);
                                                        if (string != null) {
                                                            c23Var = (c23) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj2 = arrayList.get(i6);
                                                                    i6++;
                                                                    c23 c23Var2 = (c23) obj2;
                                                                    if (Objects.equals(c23Var2.d, string)) {
                                                                        c23Var = c23Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c23Var = (c23) n;
                                                        }
                                                    } else {
                                                        c23Var = (c23) list2.get(0);
                                                    }
                                                    if (c23Var != null) {
                                                        rt6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                rt6Var.setText(i4.substring(0, 1));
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
                                tt6Var2.Q = false;
                                ut6 ut6Var2 = tt6Var2.k0;
                                ut6Var2.T1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    ut6Var2.S1(6, true, bundle, false);
                                    return;
                                }
                                ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
