package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class skc {
    public final gf8 a;
    public scb b;
    public String c;
    public boolean d;
    public uc1 e;
    public x18 f;
    public ArrayList g;
    public pcb h;
    public boolean i;
    public final apa j = new apa(this, (byte) 13);

    public skc(gf8 gf8Var) {
        this.a = gf8Var;
    }

    public final void a(int i, qcb qcbVar) {
        qcb qcbVar2;
        String o;
        scb scbVar;
        un3 un3Var;
        if (qcbVar != null && (!DictationAsr.x(i) || !wo3.h())) {
            qcbVar2 = null;
        } else {
            qcbVar2 = qcbVar;
        }
        if (qcbVar2 == null) {
            o = null;
        } else {
            o = qcbVar2.o();
        }
        if (TextUtils.equals(o, this.c)) {
            return;
        }
        c();
        scb scbVar2 = this.b;
        if (scbVar2 != null) {
            scbVar2.c();
            this.b = null;
        }
        this.c = o;
        if (qcbVar2 != null) {
            scb scbVar3 = new scb(qcbVar2, 0L, 0L, new j9c(this, r9, (byte) 21));
            this.b = scbVar3;
            scb[] scbVarArr = {scbVar3};
            if (scbVar3.f != null && fg7.e1().getBoolean("asr_video_captions", false) && (un3Var = (scbVar = this.b).f) != null && (DictationAsr.B((sn3) un3Var.b) || DictationAsr.z((sn3) scbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        scb scbVar;
        int i;
        String t;
        gf8 gf8Var = this.a;
        PhotoViewer photoViewer = gf8Var.a;
        if (!this.d && (scbVar = this.b) != null && scbVar.f != null) {
            this.d = true;
            x18 x18Var = this.f;
            int i2 = -1;
            if (x18Var != null) {
                if (x18Var.getParent() == null) {
                    nh8 nh8Var = photoViewer.f0;
                    x18 x18Var2 = this.f;
                    xh8 xh8Var = photoViewer.i3;
                    if (xh8Var != null) {
                        i2 = nh8Var.indexOfChild(xh8Var);
                    }
                    nh8Var.addView(x18Var2, i2, vxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                x18 x18Var3 = new x18(photoViewer.f0.getContext(), (byte) 1);
                this.f = x18Var3;
                x18Var3.setEnabled(false);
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
                nh8 nh8Var2 = photoViewer.f0;
                x18 x18Var4 = this.f;
                xh8 xh8Var2 = photoViewer.i3;
                if (xh8Var2 != null) {
                    i2 = nh8Var2.indexOfChild(xh8Var2);
                }
                nh8Var2.addView(x18Var4, i2, vxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            scb scbVar2 = this.b;
            scbVar2.n = new lyb(gf8Var, (byte) 10);
            scbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = gl.q.x;
            }
            scbVar2.u = new rc1(textPaint, (byte) 1);
            scbVar2.v = (((i - gl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            nh8 nh8Var3 = photoViewer.f0;
            atb atbVar = photoViewer.w2;
            un3 un3Var = scbVar2.f;
            if (un3Var == null) {
                t = "";
            } else {
                t = ho3.t(un3Var.u());
            }
            uc1 uc1Var = new uc1(context, nh8Var3, atbVar, t, new j9c(this, scbVar2, (byte) 22));
            this.e = uc1Var;
            scbVar2.h(0L, 0L, new is9(this, uc1Var, scbVar2));
            x18 x18Var5 = this.f;
            apa apaVar = this.j;
            x18Var5.removeCallbacks(apaVar);
            this.f.postOnAnimation(apaVar);
        }
    }

    public final void c() {
        scb scbVar = this.b;
        if (scbVar != null) {
            scbVar.i();
        }
        uc1 uc1Var = this.e;
        if (uc1Var != null) {
            uc1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        x18 x18Var = this.f;
        if (x18Var != null) {
            x18Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        scb scbVar = this.b;
        if (scbVar != null && scbVar.f != null) {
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
