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
public final class qk6 implements RequestDelegate {
    public final byte a;
    public final wk6 b;

    public qk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        kz2 kz2Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wk6 wk6Var2 = wk6Var;
                        switch (b2) {
                            case 0:
                                tk6 tk6Var = wk6Var2.a;
                                HashMap hashMap = wk6Var2.J;
                                ArrayList arrayList = wk6Var2.H;
                                HashMap hashMap2 = wk6Var2.I;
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
                                    xk6 xk6Var = wk6Var2.h0;
                                    if (xk6Var.G == 2) {
                                        i = ((e) xk6Var).currentAccount;
                                        String h = pb8.h(dgc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(h)) {
                                            if (h.length() > 4) {
                                                for (int i4 = 4; i4 >= 1; i4--) {
                                                    String substring = h.substring(0, i4);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        kz2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = fg7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object m = pp1.m(1, list2);
                                                        if (string != null) {
                                                            kz2Var = (kz2) m;
                                                            int size = arrayList.size();
                                                            int i5 = 0;
                                                            while (true) {
                                                                if (i5 < size) {
                                                                    Object obj2 = arrayList.get(i5);
                                                                    i5++;
                                                                    kz2 kz2Var2 = (kz2) obj2;
                                                                    if (Objects.equals(kz2Var2.d, string)) {
                                                                        kz2Var = kz2Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            kz2Var = (kz2) m;
                                                        }
                                                    } else {
                                                        kz2Var = (kz2) list2.get(0);
                                                    }
                                                    if (kz2Var != null) {
                                                        tk6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                tk6Var.setText(h.substring(0, 1));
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
                                wk6Var2.N = false;
                                xk6 xk6Var2 = wk6Var2.h0;
                                xk6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        ij.u0(xk6Var2.getParentActivity(), ue6.M0(2131743465, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    xk6Var2.J1(6, true, bundle, false);
                                    return;
                                }
                                xk6Var2.z1(ue6.M0(2131745788, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        kz2 kz2Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wk6 wk6Var2 = wk6Var;
                        switch (b2) {
                            case 0:
                                tk6 tk6Var = wk6Var2.a;
                                HashMap hashMap = wk6Var2.J;
                                ArrayList arrayList = wk6Var2.H;
                                HashMap hashMap2 = wk6Var2.I;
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
                                    xk6 xk6Var = wk6Var2.h0;
                                    if (xk6Var.G == 2) {
                                        i = ((e) xk6Var).currentAccount;
                                        String h = pb8.h(dgc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(h)) {
                                            if (h.length() > 4) {
                                                for (int i4 = 4; i4 >= 1; i4--) {
                                                    String substring = h.substring(0, i4);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        kz2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = fg7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object m = pp1.m(1, list2);
                                                        if (string != null) {
                                                            kz2Var = (kz2) m;
                                                            int size = arrayList.size();
                                                            int i5 = 0;
                                                            while (true) {
                                                                if (i5 < size) {
                                                                    Object obj2 = arrayList.get(i5);
                                                                    i5++;
                                                                    kz2 kz2Var2 = (kz2) obj2;
                                                                    if (Objects.equals(kz2Var2.d, string)) {
                                                                        kz2Var = kz2Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            kz2Var = (kz2) m;
                                                        }
                                                    } else {
                                                        kz2Var = (kz2) list2.get(0);
                                                    }
                                                    if (kz2Var != null) {
                                                        tk6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                tk6Var.setText(h.substring(0, 1));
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
                                wk6Var2.N = false;
                                xk6 xk6Var2 = wk6Var2.h0;
                                xk6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        ij.u0(xk6Var2.getParentActivity(), ue6.M0(2131743465, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    xk6Var2.J1(6, true, bundle, false);
                                    return;
                                }
                                xk6Var2.z1(ue6.M0(2131745788, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
