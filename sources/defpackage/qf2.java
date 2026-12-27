package defpackage;

import android.graphics.RectF;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
public final class qf2 {
    public final boolean a;
    public final ImageReceiver b;
    public final je0 c;
    public final RectF d;
    public final p71 e;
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
    public e4a s;
    public int t;
    public wn6 u;
    public boolean v;
    public final float[] w;
    public final wf2 x;

    public qf2(wf2 wf2Var, boolean z) {
        this.x = wf2Var;
        ImageReceiver imageReceiver = new ImageReceiver(wf2Var);
        this.b = imageReceiver;
        this.c = new je0((krd) null);
        this.d = new RectF();
        this.e = new p71(wf2Var);
        this.w = new float[8];
        this.a = z;
        imageReceiver.p0(an.M(16.0f) / 2);
        if (wf2Var.R0) {
            imageReceiver.H();
        }
    }

    public final void a(java.lang.String r20, org.telegram.tgnet.TLObject r21, java.lang.CharSequence r22, android.text.TextPaint r23, java.lang.CharSequence r24, int r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf2.a(java.lang.String, org.telegram.tgnet.TLObject, java.lang.CharSequence, android.text.TextPaint, java.lang.CharSequence, int, boolean):void");
    }
}
