package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;
public final class p63 implements Runnable {
    public final byte a;
    public final q63 b;
    public final ohd c;

    public p63(q63 q63Var, ohd ohdVar, byte b) {
        this.a = b;
        this.b = q63Var;
        this.c = ohdVar;
    }

    @Override
    public final void run() {
        byte b;
        boolean z;
        String str;
        switch (this.a) {
            case 0:
                q63 q63Var = this.b;
                ohd ohdVar = this.c;
                boolean z2 = true;
                if (ohdVar != null && ohdVar.rates != null) {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        String str2 = lbf.a;
                        JSONObject jSONObject = new JSONObject(new String(d71.b(open), bm1.a));
                        ArrayList<c0c> arrayList = ohdVar.rates;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            c0c c0cVar = arrayList.get(i);
                            i++;
                            c0c c0cVar2 = c0cVar;
                            if (c0cVar2 != null) {
                                JSONObject optJSONObject = jSONObject.optJSONObject(c0cVar2.currency);
                                if (optJSONObject == null) {
                                    String str3 = c0cVar2.currency;
                                    c0cVar2.title = str3;
                                    c0cVar2.symbol = str3;
                                    c0cVar2.thousandsSeparator = ",";
                                    c0cVar2.decimalSeparator = ".";
                                    c0cVar2.spaceBetween = z2;
                                    c0cVar2.exp = 2;
                                } else {
                                    c0cVar2.title = optJSONObject.optString("title", c0cVar2.currency);
                                    String optString = optJSONObject.optString("native", c0cVar2.currency);
                                    String optString2 = optJSONObject.optString("symbol", c0cVar2.currency);
                                    if (("$".equals(optString) && !"USD".equals(c0cVar2.currency)) || "kr".equals(optString)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if ("AED".equals(c0cVar2.currency)) {
                                        str = "\u20c3";
                                    } else if ("GEL".equals(c0cVar2.currency)) {
                                        str = "₾";
                                    } else if (z) {
                                        str = optString2;
                                    } else {
                                        str = optString;
                                    }
                                    c0cVar2.symbol = str;
                                    c0cVar2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                    c0cVar2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                    c0cVar2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                    c0cVar2.spaceBetween = optJSONObject.optBoolean("space_between");
                                    c0cVar2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                    c0cVar2.exp = optJSONObject.optInt("exp", 2);
                                    if ("AED".equals(c0cVar2.currency)) {
                                        c0cVar2.title = c0cVar2.title.replace("United Arab Emirates", "UAE");
                                    } else if ("USD".equalsIgnoreCase(c0cVar2.currency)) {
                                        c0cVar2.title = c0cVar2.title.replace("United States", "US");
                                    }
                                    z2 = true;
                                }
                            }
                        }
                        open.close();
                        b = 1;
                    } catch (Exception e) {
                        b = 1;
                        ug4.g(e, true);
                    }
                } else {
                    b = 1;
                }
                nm.h3(new p63(q63Var, ohdVar, b));
                return;
            default:
                q63 q63Var2 = this.b;
                q63Var2.d = this.c;
                q63Var2.c = false;
                q63Var2.b.Z();
                return;
        }
    }
}
