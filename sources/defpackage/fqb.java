package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
public final class fqb extends DefaultHandler {
    public final HashMap E;
    public boolean F;
    public boolean G;
    public StringBuilder H;
    public boolean I;
    public int J;
    public ArrayList K;
    public Canvas a;
    public Bitmap b;
    public final hqb c;
    public final int d;
    public final int e;
    public float f;
    public final Paint h;
    public final RectF n;
    public final RectF r;
    public final Integer s;
    public final float w;
    public final int x;
    public boolean y;

    public fqb(int i, int i2, Integer num, boolean z, float f, int i3) {
        this.f = 1.0f;
        this.h = new Paint(1);
        this.n = new RectF();
        this.r = new RectF();
        this.w = 1.0f;
        this.y = false;
        this.E = new HashMap();
        this.I = false;
        this.J = 0;
        this.w = f;
        this.d = i;
        this.e = i2;
        this.s = num;
        this.x = i3;
        if (z) {
            this.c = new hqb();
        }
    }

    public final void a(defpackage.qq4 r2, java.lang.Integer r3, boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqb.a(qq4, java.lang.Integer, boolean):void");
    }

    public final boolean b(qq4 qq4Var) {
        if (!"none".equals(qq4Var.s("display"))) {
            String s = qq4Var.s("fill");
            if (s != null && s.startsWith("url(#")) {
                s.substring(5, s.length() - 1);
                return false;
            }
            Integer v = qq4Var.v("fill");
            Paint paint = this.h;
            if (v != null) {
                a(qq4Var, v, true);
                paint.setStyle(Paint.Style.FILL);
                return true;
            } else if (qq4Var.s("fill") == null && qq4Var.s("stroke") == null) {
                paint.setStyle(Paint.Style.FILL);
                Integer num = this.s;
                if (num != null) {
                    paint.setColor(num.intValue());
                    return true;
                }
                paint.setColor(-16777216);
                return true;
            }
        }
        return false;
    }

    public final boolean c(defpackage.qq4 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqb.c(qq4):boolean");
    }

    @Override
    public final void characters(char[] cArr, int i, int i2) {
        StringBuilder sb = this.H;
        if (sb != null) {
            sb.append(cArr, i, i2);
        }
    }

    public final Bitmap d() {
        return this.b;
    }

    public final List e() {
        return this.K;
    }

    @Override
    public final void endElement(String str, String str2, String str3) {
        int indexOf;
        if (this.I) {
            int i = this.J - 1;
            this.J = i;
            if (i == 0) {
                this.I = false;
                return;
            }
            return;
        }
        str2.getClass();
        char c = 65535;
        switch (str2.hashCode()) {
            case 103:
                if (str2.equals("g")) {
                    c = 0;
                    break;
                }
                break;
            case 3079438:
                if (str2.equals("defs")) {
                    c = 1;
                    break;
                }
                break;
            case 109780401:
                if (str2.equals("style")) {
                    c = 2;
                    break;
                }
                break;
            case 917656469:
                if (str2.equals("clipPath")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 3:
                this.G = false;
                return;
            case 2:
                StringBuilder sb = this.H;
                if (sb != null) {
                    String[] split = sb.toString().split("\\}");
                    for (int i2 = 0; i2 < split.length; i2++) {
                        String replace = split[i2].trim().replace("\t", "").replace("\n", "");
                        split[i2] = replace;
                        if (replace.length() != 0 && split[i2].charAt(0) == '.' && (indexOf = split[i2].indexOf(123)) >= 0) {
                            this.E.put(split[i2].substring(1, indexOf).trim(), new gqb(split[i2].substring(indexOf + 1)));
                        }
                    }
                    this.H = null;
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void f() {
        if (this.y) {
            hqb hqbVar = this.c;
            if (hqbVar != null) {
                int[] iArr = hqb.u;
                hqbVar.a.add(null);
                return;
            }
            this.a.restore();
        }
    }

    public final void g(Attributes attributes) {
        boolean z;
        String k = iqb.k("transform", attributes);
        if (k != null) {
            z = true;
        } else {
            z = false;
        }
        this.y = z;
        if (z) {
            Matrix n = iqb.n(k);
            hqb hqbVar = this.c;
            if (hqbVar != null) {
                int[] iArr = hqb.u;
                hqbVar.a.add(n);
                return;
            }
            this.a.save();
            this.a.concat(n);
        }
    }

    @Override
    public final void startElement(java.lang.String r27, java.lang.String r28, java.lang.String r29, org.xml.sax.Attributes r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqb.startElement(java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
    }

    @Override
    public final void endDocument() {
    }

    @Override
    public final void startDocument() {
    }

    public fqb(int i, int i2, Integer num, boolean z) {
        this(i, i2, num, z, 1.0f, 1);
    }
}
