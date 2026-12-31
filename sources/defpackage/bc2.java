package defpackage;

import android.graphics.RectF;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
public final class bc2 {
    public final boolean a;
    public final ImageReceiver b;
    public final nd0 c;
    public final RectF d;
    public final a61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public StaticLayout i;
    public boolean j;
    public int k;
    public float l;
    public int[] m;
    public int[] n;
    public boolean o;
    public int p;
    public int q;
    public float r;
    public rq9 s;
    public int t;
    public ge6 u;
    public boolean v;
    public final float[] w;
    public final hc2 x;

    public bc2(hc2 hc2Var, boolean z) {
        this.x = hc2Var;
        ImageReceiver imageReceiver = new ImageReceiver(hc2Var);
        this.b = imageReceiver;
        this.c = new nd0((wue) null);
        this.d = new RectF();
        this.e = new a61(hc2Var);
        this.w = new float[8];
        this.a = z;
        imageReceiver.o0(pm.M(16.0f) / 2);
        if (hc2Var.R0) {
            imageReceiver.H();
        }
    }

    public final void a(java.lang.String r20, org.telegram.tgnet.TLObject r21, java.lang.CharSequence r22, android.text.TextPaint r23, java.lang.CharSequence r24, int r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc2.a(java.lang.String, org.telegram.tgnet.TLObject, java.lang.CharSequence, android.text.TextPaint, java.lang.CharSequence, int, boolean):void");
    }
}
