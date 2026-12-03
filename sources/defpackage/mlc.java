package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class mlc {
    public final uf8 a;
    public kdb b;
    public String c;
    public boolean d;
    public gd1 e;
    public m28 f;
    public ArrayList g;
    public hdb h;
    public boolean i;
    public final opa j = new opa(this, (byte) 13);

    public mlc(uf8 uf8Var) {
        this.a = uf8Var;
    }

    public final void a(int i, idb idbVar) {
        idb idbVar2;
        String c;
        kdb kdbVar;
        no3 no3Var;
        if (idbVar != null && (!DictationAsr.x(i) || !qp3.h())) {
            idbVar2 = null;
        } else {
            idbVar2 = idbVar;
        }
        if (idbVar2 == null) {
            c = null;
        } else {
            c = idbVar2.c();
        }
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        c();
        kdb kdbVar2 = this.b;
        if (kdbVar2 != null) {
            kdbVar2.c();
            this.b = null;
        }
        this.c = c;
        if (idbVar2 != null) {
            kdb kdbVar3 = new kdb(idbVar2, 0L, 0L, new bac(this, r9, (byte) 21));
            this.b = kdbVar3;
            kdb[] kdbVarArr = {kdbVar3};
            if (kdbVar3.f != null && yg7.e1().getBoolean("asr_video_captions", false) && (no3Var = (kdbVar = this.b).f) != null && (DictationAsr.D((lo3) no3Var.b) || DictationAsr.z((lo3) kdbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        kdb kdbVar;
        int i;
        String t;
        uf8 uf8Var = this.a;
        PhotoViewer photoViewer = uf8Var.a;
        if (!this.d && (kdbVar = this.b) != null && kdbVar.f != null) {
            this.d = true;
            m28 m28Var = this.f;
            int i2 = -1;
            if (m28Var != null) {
                if (m28Var.getParent() == null) {
                    ci8 ci8Var = photoViewer.f0;
                    m28 m28Var2 = this.f;
                    mi8 mi8Var = photoViewer.i3;
                    if (mi8Var != null) {
                        i2 = ci8Var.indexOfChild(mi8Var);
                    }
                    ci8Var.addView(m28Var2, i2, sye.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                m28 m28Var3 = new m28(photoViewer.f0.getContext(), (byte) 1);
                this.f = m28Var3;
                m28Var3.setEnabled(false);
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
                ci8 ci8Var2 = photoViewer.f0;
                m28 m28Var4 = this.f;
                mi8 mi8Var2 = photoViewer.i3;
                if (mi8Var2 != null) {
                    i2 = ci8Var2.indexOfChild(mi8Var2);
                }
                ci8Var2.addView(m28Var4, i2, sye.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            kdb kdbVar2 = this.b;
            kdbVar2.n = new dzb(uf8Var, (byte) 10);
            kdbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = ol.q.x;
            }
            kdbVar2.u = new dd1(textPaint, (byte) 1);
            kdbVar2.v = (((i - ol.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            ci8 ci8Var3 = photoViewer.f0;
            rtb rtbVar = photoViewer.w2;
            no3 no3Var = kdbVar2.f;
            if (no3Var == null) {
                t = "";
            } else {
                t = cp3.t(no3Var.t());
            }
            gd1 gd1Var = new gd1(context, ci8Var3, rtbVar, t, new bac(this, kdbVar2, (byte) 22));
            this.e = gd1Var;
            kdbVar2.h(0L, 0L, new xs9(this, gd1Var, kdbVar2));
            m28 m28Var5 = this.f;
            opa opaVar = this.j;
            m28Var5.removeCallbacks(opaVar);
            this.f.postOnAnimation(opaVar);
        }
    }

    public final void c() {
        kdb kdbVar = this.b;
        if (kdbVar != null) {
            kdbVar.i();
        }
        gd1 gd1Var = this.e;
        if (gd1Var != null) {
            gd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        m28 m28Var = this.f;
        if (m28Var != null) {
            m28Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        kdb kdbVar = this.b;
        if (kdbVar != null && kdbVar.f != null) {
            if (this.d) {
                yg7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                yg7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
