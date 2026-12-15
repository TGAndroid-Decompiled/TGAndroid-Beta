package defpackage;

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;
public abstract class gcd {
    public static final int[] a = {eyb.la, eyb.Pc, eyb.Yd, eyb.Rc, eyb.Hd};
    public static final int[] b = {eyb.lb, eyb.Qc, eyb.dc, eyb.Sc, eyb.Nb};
    public static final int[] c = {eyb.ob, eyb.pb, eyb.qb};

    public static String a(ayb aybVar, boolean z) {
        boolean o;
        int[] iArr;
        int i;
        Object obj;
        String str = "light";
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        if (z) {
            iArr = b;
        } else {
            iArr = a;
        }
        try {
            int b2 = b(aybVar, z);
            if (o) {
                i = -16777216;
            } else {
                i = -1;
            }
            int s = eyb.s(i, b2);
            int u0 = eyb.u0(iArr[1], aybVar);
            int u02 = eyb.u0(iArr[2], aybVar);
            int u03 = eyb.u0(iArr[3], aybVar);
            int u04 = eyb.u0(iArr[4], aybVar);
            int u05 = eyb.u0(eyb.xi, aybVar);
            int u06 = eyb.u0(eyb.Bi, aybVar);
            int s2 = eyb.s(s, eyb.p1(0.1f, u04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(s, s));
            jSONObject.put("text_color", c(u0, s));
            jSONObject.put("hint_color", c(u02, s));
            jSONObject.put("link_color", c(u03, s));
            jSONObject.put("button_color", c(u05, s));
            jSONObject.put("button_text_color", c(u06, u05));
            jSONObject.put("secondary_bg_color", c(s2, s));
            jSONObject.put("accent_text_color", c(u04, s));
            jSONObject.put("subtitle_text_color", c(u02, s));
            jSONObject.put("destructive_text_color", c(eyb.u0(eyb.j7, aybVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(eyb.p1(0.12f, u0), s));
            jSONObject.put("header_bg_color", c(s2, s));
            jSONObject.put("bottom_bar_bg_color", c(s2, s));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(u04, s));
            JSONObject jSONObject3 = new JSONObject();
            if (!o) {
                obj = "light";
            } else {
                obj = "dark";
            }
            jSONObject3.put("colorScheme", obj);
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            cg4.g(e, true);
            StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
            if (o) {
                str = "dark";
            }
            return o40.l(sb, str, "\"}");
        }
    }

    public static int b(ayb aybVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (z) {
            i = b[0];
        } else {
            i = a[0];
        }
        int u0 = eyb.u0(i, aybVar);
        if (z) {
            int[] iArr = c;
            int i4 = iArr[0];
            if (aybVar != null) {
                i2 = aybVar.k(i4);
            } else {
                i2 = eyb.dm.get(i4);
            }
            if (i2 != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i5 = 1;
                for (int i6 : iArr) {
                    if (aybVar != null) {
                        i3 = aybVar.k(i6);
                    } else {
                        i3 = eyb.dm.get(i6);
                    }
                    if (i3 != 0) {
                        int red2 = Color.red(i3) + red;
                        int green2 = Color.green(i3) + green;
                        i5++;
                        blue = Color.blue(i3) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(u0), red / i5, green / i5, blue / i5);
            }
        }
        return u0;
    }

    public static String c(int i, int i2) {
        int s = eyb.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        String str;
        StringBuilder sb = new StringBuilder("{\"colorScheme\":\"");
        if (z) {
            str = "dark";
        } else {
            str = "light";
        }
        return o40.l(sb, str, "\"}");
    }

    public static int e(ayb aybVar, boolean z) {
        int i;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3 = 0;
        if (aybVar == null ? eyb.I.o() : aybVar.a()) {
            i = 1;
        } else {
            i = 0;
        }
        if (z) {
            iArr = b;
        } else {
            iArr = a;
        }
        for (int i4 : iArr) {
            i = (i * 31) + eyb.u0(i4, aybVar);
        }
        if (z) {
            for (int i5 : c) {
                int i6 = i * 31;
                if (aybVar != null) {
                    i2 = aybVar.k(i5);
                } else {
                    i2 = eyb.dm.get(i5);
                }
                i = i6 + i2;
            }
        }
        int u0 = (((eyb.u0(eyb.j7, aybVar) + ((eyb.u0(eyb.Bi, aybVar) + ((eyb.u0(eyb.xi, aybVar) + (i * 31)) * 31)) * 31)) * 31) + hoa.S0) * 31;
        TextPaint textPaint = eyb.i2;
        if (textPaint != null) {
            i3 = Float.floatToIntBits(textPaint.getTextSize());
        }
        return kv9.k0() + ((u0 + i3) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", hoa.S0);
        TextPaint textPaint = eyb.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        int round = Math.round(kv9.k0() / bm.p);
        jSONObject.put("padding", "8px " + round + "px");
        return jSONObject;
    }
}
