package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class vp0 extends c21 {
    public final vsb a;
    public final tp0 b;
    public final up0 c;
    public final TextView d;
    public final TextView e;
    public wp0 f;
    public int h;

    public vp0(Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.h = 0;
        this.a = vsbVar;
        tp0 tp0Var = new tp0(gl.M(10.0f));
        tp0Var.a.setColor(zsb.v0(zsb.wj, vsbVar));
        this.b = tp0Var;
        setBackground(tp0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        up0 up0Var = new up0(context, imageView);
        this.c = up0Var;
        imageView.setImageDrawable(up0Var);
        addView(imageView, rxe.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = zsb.yj;
        xtb.X(textView, i, vsbVar);
        textView.setTypeface(gl.o());
        TextView m = vo8.m(linearLayout, textView, rxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        xtb.X(m, i, vsbVar);
        linearLayout.addView(m, rxe.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((b21) null);
                return;
            }
            vsb vsbVar = this.a;
            if (i == 1) {
                f31 f31Var = new f31(vsbVar, getContext(), true);
                f31Var.e(ue6.M0(2131753059, null));
                f31Var.b = new Runnable(this) {
                    public final vp0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        vp0 vp0Var = this.b;
                        switch (b) {
                            case 0:
                                h31 bulletin = vp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                wp0 wp0Var = vp0Var.f;
                                if (wp0Var != null) {
                                    wp0Var.a();
                                    return;
                                }
                                return;
                            default:
                                h31 bulletin2 = vp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                wp0 wp0Var2 = vp0Var.f;
                                if (wp0Var2 != null && (file = wp0Var2.d) != null && file.exists()) {
                                    File file2 = wp0Var2.d;
                                    gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    f31Var.d = getBulletin();
                }
                setButton(f31Var);
            } else if (i == 2) {
                f31 f31Var2 = new f31(vsbVar, getContext(), true);
                f31Var2.e(ue6.M0(2131753058, null));
                f31Var2.b = new Runnable(this) {
                    public final vp0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        vp0 vp0Var = this.b;
                        switch (b) {
                            case 0:
                                h31 bulletin = vp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                wp0 wp0Var = vp0Var.f;
                                if (wp0Var != null) {
                                    wp0Var.a();
                                    return;
                                }
                                return;
                            default:
                                h31 bulletin2 = vp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                wp0 wp0Var2 = vp0Var.f;
                                if (wp0Var2 != null && (file = wp0Var2.d) != null && file.exists()) {
                                    File file2 = wp0Var2.d;
                                    gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    f31Var2.d = getBulletin();
                }
                setButton(f31Var2);
            }
        }
    }

    public final boolean g(wp0 wp0Var) {
        boolean z;
        wp0 wp0Var2 = this.f;
        up0 up0Var = this.c;
        if (wp0Var2 != wp0Var) {
            lm lmVar = up0Var.k;
            up0Var.h = false;
            lmVar.getClass();
            lmVar.e(true, 0.0f);
            o69 o69Var = up0Var.l;
            if (o69Var != null) {
                o69Var.x(true);
                up0Var.l = null;
            }
            lm lmVar2 = up0Var.i;
            up0Var.f = false;
            lmVar2.getClass();
            lmVar2.e(true, 0.0f);
        }
        this.f = wp0Var;
        this.d.setText(wp0Var.c);
        boolean c = wp0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = wp0Var.b();
            up0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            up0Var.f = z;
            if (z) {
                up0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            up0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(ue6.M0(2131753056, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(gl.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(gl.j0(((Long) obj).longValue(), false, false) + " / " + gl.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (wp0Var.i) {
            h31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (wp0Var.h) {
                textView.setText(ue6.M0(2131753057, null));
                setButton(2);
                if (!up0Var.h) {
                    up0Var.h = true;
                    o69 o69Var2 = new o69(2131623990, gl.M(40.0f), gl.M(40.0f));
                    up0Var.l = o69Var2;
                    o69Var2.M(up0Var.a);
                    up0Var.l.E(true);
                    up0Var.l.start();
                    up0Var.g = 1.0f;
                }
                h31 bulletin2 = getBulletin();
                if (bulletin2 != null) {
                    bulletin2.i(false);
                    bulletin2.j = 5000;
                    bulletin2.i(true);
                }
            }
            return false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        tp0 tp0Var = this.b;
        tp0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        tp0Var.e = z;
        if (z) {
            tp0Var.f = i;
        }
        tp0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        tp0 tp0Var = this.b;
        if (tp0Var != null) {
            try {
                tp0Var.a.setColor(zsb.v0(zsb.wj, this.a));
                tp0Var.invalidateSelf();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
