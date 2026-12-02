package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class nlc {
    public final vf8 a;
    public ldb b;
    public String c;
    public boolean d;
    public gd1 e;
    public n28 f;
    public ArrayList g;
    public idb h;
    public boolean i;
    public final ppa j = new ppa(this, (byte) 13);

    public nlc(vf8 vf8Var) {
        this.a = vf8Var;
    }

    public final void a(int i, jdb jdbVar) {
        jdb jdbVar2;
        String c;
        ldb ldbVar;
        no3 no3Var;
        if (jdbVar != null && (!DictationAsr.x(i) || !qp3.h())) {
            jdbVar2 = null;
        } else {
            jdbVar2 = jdbVar;
        }
        if (jdbVar2 == null) {
            c = null;
        } else {
            c = jdbVar2.c();
        }
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        c();
        ldb ldbVar2 = this.b;
        if (ldbVar2 != null) {
            ldbVar2.c();
            this.b = null;
        }
        this.c = c;
        if (jdbVar2 != null) {
            ldb ldbVar3 = new ldb(jdbVar2, 0L, 0L, new cac(this, r9, (byte) 21));
            this.b = ldbVar3;
            ldb[] ldbVarArr = {ldbVar3};
            if (ldbVar3.f != null && zg7.e1().getBoolean("asr_video_captions", false) && (no3Var = (ldbVar = this.b).f) != null && (DictationAsr.D((lo3) no3Var.b) || DictationAsr.z((lo3) ldbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        ldb ldbVar;
        int i;
        String t;
        vf8 vf8Var = this.a;
        PhotoViewer photoViewer = vf8Var.a;
        if (!this.d && (ldbVar = this.b) != null && ldbVar.f != null) {
            this.d = true;
            n28 n28Var = this.f;
            int i2 = -1;
            if (n28Var != null) {
                if (n28Var.getParent() == null) {
                    di8 di8Var = photoViewer.f0;
                    n28 n28Var2 = this.f;
                    ni8 ni8Var = photoViewer.i3;
                    if (ni8Var != null) {
                        i2 = di8Var.indexOfChild(ni8Var);
                    }
                    di8Var.addView(n28Var2, i2, tye.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                n28 n28Var3 = new n28(photoViewer.f0.getContext(), (byte) 1);
                this.f = n28Var3;
                n28Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(ol.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(0);
                this.f.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                di8 di8Var2 = photoViewer.f0;
                n28 n28Var4 = this.f;
                ni8 ni8Var2 = photoViewer.i3;
                if (ni8Var2 != null) {
                    i2 = di8Var2.indexOfChild(ni8Var2);
                }
                di8Var2.addView(n28Var4, i2, tye.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            ldb ldbVar2 = this.b;
            ldbVar2.n = new ezb(vf8Var, (byte) 10);
            ldbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = ol.q.x;
            }
            ldbVar2.u = new dd1(textPaint, (byte) 1);
            ldbVar2.v = (((i - ol.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            di8 di8Var3 = photoViewer.f0;
            stb stbVar = photoViewer.w2;
            no3 no3Var = ldbVar2.f;
            if (no3Var == null) {
                t = "";
            } else {
                t = cp3.t(no3Var.t());
            }
            gd1 gd1Var = new gd1(context, di8Var3, stbVar, t, new cac(this, ldbVar2, (byte) 22));
            this.e = gd1Var;
            ldbVar2.h(0L, 0L, new ys9(this, gd1Var, ldbVar2));
            n28 n28Var5 = this.f;
            ppa ppaVar = this.j;
            n28Var5.removeCallbacks(ppaVar);
            this.f.postOnAnimation(ppaVar);
        }
    }

    public final void c() {
        ldb ldbVar = this.b;
        if (ldbVar != null) {
            ldbVar.i();
        }
        gd1 gd1Var = this.e;
        if (gd1Var != null) {
            gd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        n28 n28Var = this.f;
        if (n28Var != null) {
            n28Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        ldb ldbVar = this.b;
        if (ldbVar != null && ldbVar.f != null) {
            if (this.d) {
                zg7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                zg7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
