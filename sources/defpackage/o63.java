package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;
public final class o63 implements Runnable {
    public final byte a;
    public final p63 b;
    public final ued c;

    public o63(p63 p63Var, ued uedVar, byte b) {
        this.a = b;
        this.b = p63Var;
        this.c = uedVar;
    }

    @Override
    public final void run() {
        byte b;
        boolean z;
        String str;
        switch (this.a) {
            case 0:
                p63 p63Var = this.b;
                ued uedVar = this.c;
                boolean z2 = true;
                if (uedVar != null && uedVar.rates != null) {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        String str2 = t7f.a;
                        JSONObject jSONObject = new JSONObject(new String(c71.b(open), am1.a));
                        ArrayList<uxb> arrayList = uedVar.rates;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            uxb uxbVar = arrayList.get(i);
                            i++;
                            uxb uxbVar2 = uxbVar;
                            if (uxbVar2 != null) {
                                JSONObject optJSONObject = jSONObject.optJSONObject(uxbVar2.currency);
                                if (optJSONObject == null) {
                                    String str3 = uxbVar2.currency;
                                    uxbVar2.title = str3;
                                    uxbVar2.symbol = str3;
                                    uxbVar2.thousandsSeparator = ",";
                                    uxbVar2.decimalSeparator = ".";
                                    uxbVar2.spaceBetween = z2;
                                    uxbVar2.exp = 2;
                                } else {
                                    uxbVar2.title = optJSONObject.optString("title", uxbVar2.currency);
                                    String optString = optJSONObject.optString("native", uxbVar2.currency);
                                    String optString2 = optJSONObject.optString("symbol", uxbVar2.currency);
                                    if (("$".equals(optString) && !"USD".equals(uxbVar2.currency)) || "kr".equals(optString)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if ("AED".equals(uxbVar2.currency)) {
                                        str = "\u20c3";
                                    } else if ("GEL".equals(uxbVar2.currency)) {
                                        str = "₾";
                                    } else if (z) {
                                        str = optString2;
                                    } else {
                                        str = optString;
                                    }
                                    uxbVar2.symbol = str;
                                    uxbVar2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                    uxbVar2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                    uxbVar2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                    uxbVar2.spaceBetween = optJSONObject.optBoolean("space_between");
                                    uxbVar2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                    uxbVar2.exp = optJSONObject.optInt("exp", 2);
                                    if ("AED".equals(uxbVar2.currency)) {
                                        uxbVar2.title = uxbVar2.title.replace("United Arab Emirates", "UAE");
                                    } else if ("USD".equalsIgnoreCase(uxbVar2.currency)) {
                                        uxbVar2.title = uxbVar2.title.replace("United States", "US");
                                    }
                                    z2 = true;
                                }
                            }
                        }
                        open.close();
                        b = 1;
                    } catch (Exception e) {
                        b = 1;
                        tg4.g(e, true);
                    }
                } else {
                    b = 1;
                }
                nm.h3(new o63(p63Var, uedVar, b));
                return;
            default:
                p63 p63Var2 = this.b;
                p63Var2.d = this.c;
                p63Var2.c = false;
                p63Var2.b.Z();
                return;
        }
    }
}
