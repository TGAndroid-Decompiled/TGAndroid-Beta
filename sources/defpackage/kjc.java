package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class kjc {
    public final be8 a;
    public nbb b;
    public String c;
    public boolean d;
    public jc1 e;
    public s08 f;
    public ArrayList g;
    public kbb h;
    public boolean i;
    public final mqa j = new mqa(this, (byte) 11);

    public kjc(be8 be8Var) {
        this.a = be8Var;
    }

    public final void a(int i, lbb lbbVar) {
        lbb lbbVar2;
        String g;
        nbb nbbVar;
        cn3 cn3Var;
        if (lbbVar != null && (!DictationAsr.x(i) || !do3.h())) {
            lbbVar2 = null;
        } else {
            lbbVar2 = lbbVar;
        }
        if (lbbVar2 == null) {
            g = null;
        } else {
            g = lbbVar2.g();
        }
        if (TextUtils.equals(g, this.c)) {
            return;
        }
        c();
        nbb nbbVar2 = this.b;
        if (nbbVar2 != null) {
            nbbVar2.c();
            this.b = null;
        }
        this.c = g;
        if (lbbVar2 != null) {
            nbb nbbVar3 = new nbb(lbbVar2, 0L, 0L, new sac(this, r9, (byte) 20));
            this.b = nbbVar3;
            nbb[] nbbVarArr = {nbbVar3};
            if (nbbVar3.f != null && ef7.e1().getBoolean("asr_video_captions", false) && (cn3Var = (nbbVar = this.b).f) != null && (DictationAsr.B((an3) cn3Var.b) || DictationAsr.z((an3) nbbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        nbb nbbVar;
        int i;
        String t;
        be8 be8Var = this.a;
        PhotoViewer photoViewer = be8Var.a;
        if (!this.d && (nbbVar = this.b) != null && nbbVar.f != null) {
            this.d = true;
            s08 s08Var = this.f;
            int i2 = -1;
            if (s08Var != null) {
                if (s08Var.getParent() == null) {
                    ig8 ig8Var = photoViewer.f0;
                    s08 s08Var2 = this.f;
                    sg8 sg8Var = photoViewer.i3;
                    if (sg8Var != null) {
                        i2 = ig8Var.indexOfChild(sg8Var);
                    }
                    ig8Var.addView(s08Var2, i2, rwe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                s08 s08Var3 = new s08(photoViewer.f0.getContext(), (byte) 1);
                this.f = s08Var3;
                s08Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(hl.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(0);
                this.f.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                ig8 ig8Var2 = photoViewer.f0;
                s08 s08Var4 = this.f;
                sg8 sg8Var2 = photoViewer.i3;
                if (sg8Var2 != null) {
                    i2 = ig8Var2.indexOfChild(sg8Var2);
                }
                ig8Var2.addView(s08Var4, i2, rwe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            nbb nbbVar2 = this.b;
            nbbVar2.n = new dxb(be8Var, (byte) 10);
            nbbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = hl.q.x;
            }
            nbbVar2.u = new gc1(textPaint, (byte) 1);
            nbbVar2.v = (((i - hl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            ig8 ig8Var3 = photoViewer.f0;
            trb trbVar = photoViewer.w2;
            cn3 cn3Var = nbbVar2.f;
            if (cn3Var == null) {
                t = "";
            } else {
                t = on3.t(cn3Var.t());
            }
            jc1 jc1Var = new jc1(context, ig8Var3, trbVar, t, new sac(this, nbbVar2, (byte) 21));
            this.e = jc1Var;
            nbbVar2.h(0L, 0L, new er9(this, jc1Var, nbbVar2));
            s08 s08Var5 = this.f;
            mqa mqaVar = this.j;
            s08Var5.removeCallbacks(mqaVar);
            this.f.postOnAnimation(mqaVar);
        }
    }

    public final void c() {
        nbb nbbVar = this.b;
        if (nbbVar != null) {
            nbbVar.i();
        }
        jc1 jc1Var = this.e;
        if (jc1Var != null) {
            jc1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        s08 s08Var = this.f;
        if (s08Var != null) {
            s08Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        nbb nbbVar = this.b;
        if (nbbVar != null && nbbVar.f != null) {
            if (this.d) {
                ef7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                ef7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
