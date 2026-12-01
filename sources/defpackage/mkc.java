package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class mkc {
    public final cf8 a;
    public ocb b;
    public String c;
    public boolean d;
    public uc1 e;
    public t18 f;
    public ArrayList g;
    public lcb h;
    public boolean i;
    public final woa j = new woa(this, (byte) 13);

    public mkc(cf8 cf8Var) {
        this.a = cf8Var;
    }

    public final void a(int i, mcb mcbVar) {
        mcb mcbVar2;
        String o;
        ocb ocbVar;
        un3 un3Var;
        if (mcbVar != null && (!DictationAsr.x(i) || !wo3.h())) {
            mcbVar2 = null;
        } else {
            mcbVar2 = mcbVar;
        }
        if (mcbVar2 == null) {
            o = null;
        } else {
            o = mcbVar2.o();
        }
        if (TextUtils.equals(o, this.c)) {
            return;
        }
        c();
        ocb ocbVar2 = this.b;
        if (ocbVar2 != null) {
            ocbVar2.c();
            this.b = null;
        }
        this.c = o;
        if (mcbVar2 != null) {
            ocb ocbVar3 = new ocb(mcbVar2, 0L, 0L, new ubc(this, r9, (byte) 20));
            this.b = ocbVar3;
            ocb[] ocbVarArr = {ocbVar3};
            if (ocbVar3.f != null && fg7.e1().getBoolean("asr_video_captions", false) && (un3Var = (ocbVar = this.b).f) != null && (DictationAsr.B((sn3) un3Var.b) || DictationAsr.z((sn3) ocbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        ocb ocbVar;
        int i;
        String t;
        cf8 cf8Var = this.a;
        PhotoViewer photoViewer = cf8Var.a;
        if (!this.d && (ocbVar = this.b) != null && ocbVar.f != null) {
            this.d = true;
            t18 t18Var = this.f;
            int i2 = -1;
            if (t18Var != null) {
                if (t18Var.getParent() == null) {
                    jh8 jh8Var = photoViewer.f0;
                    t18 t18Var2 = this.f;
                    th8 th8Var = photoViewer.i3;
                    if (th8Var != null) {
                        i2 = jh8Var.indexOfChild(th8Var);
                    }
                    jh8Var.addView(t18Var2, i2, rxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                t18 t18Var3 = new t18(photoViewer.f0.getContext(), (byte) 1);
                this.f = t18Var3;
                t18Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(gl.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(0);
                this.f.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                jh8 jh8Var2 = photoViewer.f0;
                t18 t18Var4 = this.f;
                th8 th8Var2 = photoViewer.i3;
                if (th8Var2 != null) {
                    i2 = jh8Var2.indexOfChild(th8Var2);
                }
                jh8Var2.addView(t18Var4, i2, rxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            ocb ocbVar2 = this.b;
            ocbVar2.n = new vxb(cf8Var, (byte) 11);
            ocbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = gl.q.x;
            }
            ocbVar2.u = new rc1(textPaint, (byte) 1);
            ocbVar2.v = (((i - gl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            jh8 jh8Var3 = photoViewer.f0;
            vsb vsbVar = photoViewer.w2;
            un3 un3Var = ocbVar2.f;
            if (un3Var == null) {
                t = "";
            } else {
                t = ho3.t(un3Var.u());
            }
            uc1 uc1Var = new uc1(context, jh8Var3, vsbVar, t, new ubc(this, ocbVar2, (byte) 21));
            this.e = uc1Var;
            ocbVar2.h(0L, 0L, new ds9(this, uc1Var, ocbVar2));
            t18 t18Var5 = this.f;
            woa woaVar = this.j;
            t18Var5.removeCallbacks(woaVar);
            this.f.postOnAnimation(woaVar);
        }
    }

    public final void c() {
        ocb ocbVar = this.b;
        if (ocbVar != null) {
            ocbVar.i();
        }
        uc1 uc1Var = this.e;
        if (uc1Var != null) {
            uc1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        t18 t18Var = this.f;
        if (t18Var != null) {
            t18Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        ocb ocbVar = this.b;
        if (ocbVar != null && ocbVar.f != null) {
            if (this.d) {
                fg7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                fg7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
