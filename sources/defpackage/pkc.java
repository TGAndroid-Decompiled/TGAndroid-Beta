package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class pkc {
    public final ff8 a;
    public rcb b;
    public String c;
    public boolean d;
    public uc1 e;
    public w18 f;
    public ArrayList g;
    public ocb h;
    public boolean i;
    public final zoa j = new zoa(this, (byte) 13);

    public pkc(ff8 ff8Var) {
        this.a = ff8Var;
    }

    public final void a(int i, pcb pcbVar) {
        pcb pcbVar2;
        String o;
        rcb rcbVar;
        vn3 vn3Var;
        if (pcbVar != null && (!DictationAsr.x(i) || !xo3.h())) {
            pcbVar2 = null;
        } else {
            pcbVar2 = pcbVar;
        }
        if (pcbVar2 == null) {
            o = null;
        } else {
            o = pcbVar2.o();
        }
        if (TextUtils.equals(o, this.c)) {
            return;
        }
        c();
        rcb rcbVar2 = this.b;
        if (rcbVar2 != null) {
            rcbVar2.c();
            this.b = null;
        }
        this.c = o;
        if (pcbVar2 != null) {
            rcb rcbVar3 = new rcb(pcbVar2, 0L, 0L, new xbc(this, r9, (byte) 20));
            this.b = rcbVar3;
            rcb[] rcbVarArr = {rcbVar3};
            if (rcbVar3.f != null && fg7.e1().getBoolean("asr_video_captions", false) && (vn3Var = (rcbVar = this.b).f) != null && (DictationAsr.B((tn3) vn3Var.b) || DictationAsr.z((tn3) rcbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        rcb rcbVar;
        int i;
        String t;
        ff8 ff8Var = this.a;
        PhotoViewer photoViewer = ff8Var.a;
        if (!this.d && (rcbVar = this.b) != null && rcbVar.f != null) {
            this.d = true;
            w18 w18Var = this.f;
            int i2 = -1;
            if (w18Var != null) {
                if (w18Var.getParent() == null) {
                    mh8 mh8Var = photoViewer.f0;
                    w18 w18Var2 = this.f;
                    wh8 wh8Var = photoViewer.i3;
                    if (wh8Var != null) {
                        i2 = mh8Var.indexOfChild(wh8Var);
                    }
                    mh8Var.addView(w18Var2, i2, uxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                w18 w18Var3 = new w18(photoViewer.f0.getContext(), (byte) 1);
                this.f = w18Var3;
                w18Var3.setEnabled(false);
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
                mh8 mh8Var2 = photoViewer.f0;
                w18 w18Var4 = this.f;
                wh8 wh8Var2 = photoViewer.i3;
                if (wh8Var2 != null) {
                    i2 = mh8Var2.indexOfChild(wh8Var2);
                }
                mh8Var2.addView(w18Var4, i2, uxe.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            rcb rcbVar2 = this.b;
            rcbVar2.n = new yxb(ff8Var, (byte) 11);
            rcbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = gl.q.x;
            }
            rcbVar2.u = new rc1(textPaint, (byte) 1);
            rcbVar2.v = (((i - gl.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            mh8 mh8Var3 = photoViewer.f0;
            ysb ysbVar = photoViewer.w2;
            vn3 vn3Var = rcbVar2.f;
            if (vn3Var == null) {
                t = "";
            } else {
                t = io3.t(vn3Var.u());
            }
            uc1 uc1Var = new uc1(context, mh8Var3, ysbVar, t, new xbc(this, rcbVar2, (byte) 21));
            this.e = uc1Var;
            rcbVar2.h(0L, 0L, new gs9(this, uc1Var, rcbVar2));
            w18 w18Var5 = this.f;
            zoa zoaVar = this.j;
            w18Var5.removeCallbacks(zoaVar);
            this.f.postOnAnimation(zoaVar);
        }
    }

    public final void c() {
        rcb rcbVar = this.b;
        if (rcbVar != null) {
            rcbVar.i();
        }
        uc1 uc1Var = this.e;
        if (uc1Var != null) {
            uc1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        w18 w18Var = this.f;
        if (w18Var != null) {
            w18Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        rcb rcbVar = this.b;
        if (rcbVar != null && rcbVar.f != null) {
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
