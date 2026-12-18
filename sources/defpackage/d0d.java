package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class d0d {
    public final dq8 a;
    public ppb b;
    public String c;
    public boolean d;
    public le1 e;
    public tc8 f;
    public ArrayList g;
    public mpb h;
    public boolean i;
    public float j;
    public final x1b k = new x1b(this, (byte) 12);

    public d0d(dq8 dq8Var) {
        this.a = dq8Var;
    }

    public static boolean a(ug7 ug7Var, long j) {
        if (ug7Var != null && ug7Var.k != null && j != 0 && ug7Var.f1() > 0 && !ug7Var.r1) {
            return true;
        }
        return false;
    }

    public final void b(int r21, defpackage.npb r22, defpackage.ug7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0d.b(int, npb, ug7):void");
    }

    public final void c() {
        ppb ppbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (ppbVar = this.b) != null && ppbVar.f != null) {
            this.d = true;
            tc8 tc8Var = this.f;
            int i = -1;
            if (tc8Var != null) {
                if (tc8Var.getParent() == null) {
                    ls8 ls8Var = photoViewer.i0;
                    tc8 tc8Var2 = this.f;
                    vs8 vs8Var = photoViewer.l3;
                    if (vs8Var != null) {
                        i = ls8Var.indexOfChild(vs8Var);
                    }
                    ls8Var.addView(tc8Var2, i, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                tc8 tc8Var3 = new tc8(photoViewer.i0.getContext(), (byte) 1);
                this.f = tc8Var3;
                tc8Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(cm.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(2);
                this.f.setHyphenationFrequency(0);
                this.f.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                ls8 ls8Var2 = photoViewer.i0;
                tc8 tc8Var4 = this.f;
                vs8 vs8Var2 = photoViewer.l3;
                if (vs8Var2 != null) {
                    i = ls8Var2.indexOfChild(vs8Var2);
                }
                ls8Var2.addView(tc8Var4, i, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            ppb ppbVar2 = this.b;
            this.j = 0.0f;
            f();
            Context context = this.f.getContext();
            ls8 ls8Var3 = photoViewer.i0;
            f6c f6cVar = photoViewer.z2;
            re3 re3Var = ppbVar2.f;
            if (re3Var == null) {
                t = "";
            } else {
                t = ns3.t(re3Var.q());
            }
            le1 le1Var = new le1(context, ls8Var3, f6cVar, t, new gyc(this, ppbVar2, (byte) 5));
            this.e = le1Var;
            ppbVar2.q(0L, 0L, new e29(this, le1Var, ppbVar2, (byte) 20));
            tc8 tc8Var5 = this.f;
            x1b x1bVar = this.k;
            tc8Var5.removeCallbacks(x1bVar);
            this.f.postOnAnimation(x1bVar);
        }
    }

    public final void d() {
        ppb ppbVar = this.b;
        if (ppbVar != null) {
            ppbVar.r();
        }
        le1 le1Var = this.e;
        if (le1Var != null) {
            le1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        tc8 tc8Var = this.f;
        if (tc8Var != null) {
            tc8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        ppb ppbVar = this.b;
        if (ppbVar != null && ppbVar.f != null) {
            if (this.d) {
                ep7.e1().edit().putBoolean("asr_video_captions", false).apply();
                d();
            } else {
                ep7.e1().edit().putBoolean("asr_video_captions", true).apply();
                c();
            }
            this.a.a();
        }
    }

    public final void f() {
        int i;
        PhotoViewer photoViewer = this.a.a;
        if (photoViewer.i0.getWidth() > 0) {
            i = photoViewer.i0.getWidth();
        } else {
            i = cm.q.x;
        }
        float min = (Math.min(i - cm.M(32.0f), cm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.j && min > 0.0f) {
            this.j = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            ppb ppbVar = this.b;
            if (ppbVar != null) {
                ppbVar.p(new ie1(textPaint, (byte) 1), min * 0.96f, 2);
            }
        }
    }
}
