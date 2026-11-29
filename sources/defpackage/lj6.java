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
public final class lj6 implements RequestDelegate {
    public final byte a;
    public final qj6 b;

    public lj6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        mz2 mz2Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qj6 qj6Var2 = qj6Var;
                        switch (b2) {
                            case 0:
                                oj6 oj6Var = qj6Var2.a;
                                HashMap hashMap = qj6Var2.J;
                                ArrayList arrayList = qj6Var2.H;
                                HashMap hashMap2 = qj6Var2.I;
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
                                    rj6 rj6Var = qj6Var2.h0;
                                    if (rj6Var.G == 2) {
                                        i = ((e) rj6Var).currentAccount;
                                        String h = o98.h(aec.h(i).d(), false);
                                        if (!TextUtils.isEmpty(h)) {
                                            if (h.length() > 4) {
                                                for (int i4 = 4; i4 >= 1; i4--) {
                                                    String substring = h.substring(0, i4);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        mz2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ye7.f1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object m = bq1.m(1, list2);
                                                        if (string != null) {
                                                            mz2Var = (mz2) m;
                                                            int size = arrayList.size();
                                                            int i5 = 0;
                                                            while (true) {
                                                                if (i5 < size) {
                                                                    Object obj2 = arrayList.get(i5);
                                                                    i5++;
                                                                    mz2 mz2Var2 = (mz2) obj2;
                                                                    if (Objects.equals(mz2Var2.d, string)) {
                                                                        mz2Var = mz2Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            mz2Var = (mz2) m;
                                                        }
                                                    } else {
                                                        mz2Var = (mz2) list2.get(0);
                                                    }
                                                    if (mz2Var != null) {
                                                        oj6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                oj6Var.setText(h.substring(0, 1));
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
                                qj6Var2.N = false;
                                rj6 rj6Var2 = qj6Var2.h0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    rj6Var2.J1(6, true, bundle, false);
                                    return;
                                }
                                rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        mz2 mz2Var;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qj6 qj6Var2 = qj6Var;
                        switch (b2) {
                            case 0:
                                oj6 oj6Var = qj6Var2.a;
                                HashMap hashMap = qj6Var2.J;
                                ArrayList arrayList = qj6Var2.H;
                                HashMap hashMap2 = qj6Var2.I;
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
                                    rj6 rj6Var = qj6Var2.h0;
                                    if (rj6Var.G == 2) {
                                        i = ((e) rj6Var).currentAccount;
                                        String h = o98.h(aec.h(i).d(), false);
                                        if (!TextUtils.isEmpty(h)) {
                                            if (h.length() > 4) {
                                                for (int i4 = 4; i4 >= 1; i4--) {
                                                    String substring = h.substring(0, i4);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        mz2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ye7.f1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object m = bq1.m(1, list2);
                                                        if (string != null) {
                                                            mz2Var = (mz2) m;
                                                            int size = arrayList.size();
                                                            int i5 = 0;
                                                            while (true) {
                                                                if (i5 < size) {
                                                                    Object obj2 = arrayList.get(i5);
                                                                    i5++;
                                                                    mz2 mz2Var2 = (mz2) obj2;
                                                                    if (Objects.equals(mz2Var2.d, string)) {
                                                                        mz2Var = mz2Var2;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            mz2Var = (mz2) m;
                                                        }
                                                    } else {
                                                        mz2Var = (mz2) list2.get(0);
                                                    }
                                                    if (mz2Var != null) {
                                                        oj6Var.setText(substring);
                                                        return;
                                                    }
                                                }
                                                oj6Var.setText(h.substring(0, 1));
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
                                qj6Var2.N = false;
                                rj6 rj6Var2 = qj6Var2.h0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                    rj6Var2.J1(6, true, bundle, false);
                                    return;
                                }
                                rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
