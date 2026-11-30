package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class cic {
    public final tc8 a;
    public gab b;
    public String c;
    public boolean d;
    public ce4 e;
    public lz7 f;
    public ArrayList g;
    public dab h;
    public boolean i;
    public final pxa j = new pxa(this, (byte) 10);

    public cic(tc8 tc8Var) {
        this.a = tc8Var;
    }

    public final void a(int i, eab eabVar) {
        eab eabVar2;
        String g;
        gab gabVar;
        zm3 zm3Var;
        if (eabVar != null && (!DictationAsr.x(i) || !ao3.h())) {
            eabVar2 = null;
        } else {
            eabVar2 = eabVar;
        }
        if (eabVar2 == null) {
            g = null;
        } else {
            g = eabVar2.g();
        }
        if (TextUtils.equals(g, this.c)) {
            return;
        }
        c();
        gab gabVar2 = this.b;
        if (gabVar2 != null) {
            gabVar2.c();
            this.b = null;
        }
        this.c = g;
        if (eabVar2 != null) {
            gab gabVar3 = new gab(eabVar2, 0L, 0L, new n9c(this, r9, (byte) 19));
            this.b = gabVar3;
            gab[] gabVarArr = {gabVar3};
            if (gabVar3.f != null && ce7.e1().getBoolean("asr_video_captions", false) && (zm3Var = (gabVar = this.b).f) != null && (DictationAsr.B((xm3) zm3Var.b) || DictationAsr.z((xm3) gabVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        gab gabVar;
        int i;
        String t;
        tc8 tc8Var = this.a;
        PhotoViewer photoViewer = tc8Var.a;
        if (!this.d && (gabVar = this.b) != null && gabVar.f != null) {
            this.d = true;
            lz7 lz7Var = this.f;
            int i2 = -1;
            if (lz7Var != null) {
                if (lz7Var.getParent() == null) {
                    af8 af8Var = photoViewer.f0;
                    lz7 lz7Var2 = this.f;
                    kf8 kf8Var = photoViewer.i3;
                    if (kf8Var != null) {
                        i2 = af8Var.indexOfChild(kf8Var);
                    }
                    af8Var.addView(lz7Var2, i2, que.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                lz7 lz7Var3 = new lz7(photoViewer.f0.getContext(), (byte) 1);
                this.f = lz7Var3;
                lz7Var3.setEnabled(false);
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
                af8 af8Var2 = photoViewer.f0;
                lz7 lz7Var4 = this.f;
                kf8 kf8Var2 = photoViewer.i3;
                if (kf8Var2 != null) {
                    i2 = af8Var2.indexOfChild(kf8Var2);
                }
                af8Var2.addView(lz7Var4, i2, que.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            gab gabVar2 = this.b;
            gabVar2.n = new lvb(tc8Var, (byte) 11);
            gabVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = gl.q.x;
            }
            gabVar2.u = new gc1(textPaint, (byte) 1);
            gabVar2.v = (((i - gl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            af8 af8Var3 = photoViewer.f0;
            kqb kqbVar = photoViewer.w2;
            zm3 zm3Var = gabVar2.f;
            if (zm3Var == null) {
                t = "";
            } else {
                t = ln3.t(zm3Var.t());
            }
            ce4 ce4Var = new ce4(context, af8Var3, kqbVar, t, new n9c(this, gabVar2, (byte) 20));
            this.e = ce4Var;
            gabVar2.h(0L, 0L, new uq9(this, ce4Var, gabVar2));
            lz7 lz7Var5 = this.f;
            pxa pxaVar = this.j;
            lz7Var5.removeCallbacks(pxaVar);
            this.f.postOnAnimation(pxaVar);
        }
    }

    public final void c() {
        gab gabVar = this.b;
        if (gabVar != null) {
            gabVar.i();
        }
        ce4 ce4Var = this.e;
        if (ce4Var != null) {
            ce4Var.f = null;
            w21 w21Var = (w21) ce4Var.g;
            if (w21Var != null) {
                w21Var.b();
                ce4Var.g = null;
            }
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        lz7 lz7Var = this.f;
        if (lz7Var != null) {
            lz7Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        gab gabVar = this.b;
        if (gabVar != null && gabVar.f != null) {
            if (this.d) {
                ce7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                ce7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
