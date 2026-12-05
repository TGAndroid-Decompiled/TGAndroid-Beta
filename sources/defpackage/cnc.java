package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class cnc {
    public final dh8 a;
    public afb b;
    public String c;
    public boolean d;
    public hd1 e;
    public v38 f;
    public ArrayList g;
    public xeb h;
    public boolean i;
    public final wqa j = new wqa(this, (byte) 13);

    public cnc(dh8 dh8Var) {
        this.a = dh8Var;
    }

    public final void a(int i, yeb yebVar) {
        yeb yebVar2;
        String c;
        afb afbVar;
        oo3 oo3Var;
        if (yebVar != null && !DictationAsr.H(i)) {
            yebVar2 = null;
        } else {
            yebVar2 = yebVar;
        }
        if (yebVar2 == null) {
            c = null;
        } else {
            c = yebVar2.c();
        }
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        c();
        afb afbVar2 = this.b;
        if (afbVar2 != null) {
            afbVar2.c();
            this.b = null;
        }
        this.c = c;
        if (yebVar2 != null) {
            afb afbVar3 = new afb(yebVar2, 0L, 0L, new umc(this, r9, (byte) 2));
            this.b = afbVar3;
            afb[] afbVarArr = {afbVar3};
            if (afbVar3.f != null && kh7.e1().getBoolean("asr_video_captions", false) && (oo3Var = (afbVar = this.b).f) != null && (DictationAsr.F((mo3) oo3Var.b) || DictationAsr.B((mo3) afbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        afb afbVar;
        int i;
        String t;
        dh8 dh8Var = this.a;
        PhotoViewer photoViewer = dh8Var.a;
        if (!this.d && (afbVar = this.b) != null && afbVar.f != null) {
            this.d = true;
            v38 v38Var = this.f;
            int i2 = -1;
            if (v38Var != null) {
                if (v38Var.getParent() == null) {
                    kj8 kj8Var = photoViewer.f0;
                    v38 v38Var2 = this.f;
                    uj8 uj8Var = photoViewer.i3;
                    if (uj8Var != null) {
                        i2 = kj8Var.indexOfChild(uj8Var);
                    }
                    kj8Var.addView(v38Var2, i2, j0f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                v38 v38Var3 = new v38(photoViewer.f0.getContext(), (byte) 1);
                this.f = v38Var3;
                v38Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(pl.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(0);
                this.f.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                kj8 kj8Var2 = photoViewer.f0;
                v38 v38Var4 = this.f;
                uj8 uj8Var2 = photoViewer.i3;
                if (uj8Var2 != null) {
                    i2 = kj8Var2.indexOfChild(uj8Var2);
                }
                kj8Var2.addView(v38Var4, i2, j0f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            afb afbVar2 = this.b;
            afbVar2.n = new t0c(dh8Var, (byte) 10);
            afbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = pl.q.x;
            }
            afbVar2.u = new ed1(textPaint, (byte) 1);
            afbVar2.v = (((i - pl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            kj8 kj8Var3 = photoViewer.f0;
            hvb hvbVar = photoViewer.w2;
            oo3 oo3Var = afbVar2.f;
            if (oo3Var == null) {
                t = "";
            } else {
                t = dp3.t(oo3Var.t());
            }
            hd1 hd1Var = new hd1(context, kj8Var3, hvbVar, t, new umc(this, afbVar2, (byte) 3));
            this.e = hd1Var;
            afbVar2.h(0L, 0L, new du9(this, hd1Var, afbVar2));
            v38 v38Var5 = this.f;
            wqa wqaVar = this.j;
            v38Var5.removeCallbacks(wqaVar);
            this.f.postOnAnimation(wqaVar);
        }
    }

    public final void c() {
        afb afbVar = this.b;
        if (afbVar != null) {
            afbVar.i();
        }
        hd1 hd1Var = this.e;
        if (hd1Var != null) {
            hd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        v38 v38Var = this.f;
        if (v38Var != null) {
            v38Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        afb afbVar = this.b;
        if (afbVar != null && afbVar.f != null) {
            if (this.d) {
                kh7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                kh7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
