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
public final class kp0 extends r11 {
    public final kqb a;
    public final ip0 b;
    public final jp0 c;
    public final TextView d;
    public final TextView e;
    public lp0 f;
    public int h;

    public kp0(Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.h = 0;
        this.a = kqbVar;
        ip0 ip0Var = new ip0(gl.M(10.0f));
        ip0Var.a.setColor(pqb.v0(pqb.wj, kqbVar));
        this.b = ip0Var;
        setBackground(ip0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jp0 jp0Var = new jp0(context, imageView);
        this.c = jp0Var;
        imageView.setImageDrawable(jp0Var);
        addView(imageView, que.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = pqb.yj;
        nrb.X(textView, i, kqbVar);
        textView.setTypeface(gl.o());
        TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        nrb.X(m, i, kqbVar);
        linearLayout.addView(m, que.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((q11) null);
                return;
            }
            kqb kqbVar = this.a;
            if (i == 1) {
                u21 u21Var = new u21(kqbVar, getContext(), true);
                u21Var.e(sc6.M0(2131753059, null));
                u21Var.b = new Runnable(this) {
                    public final kp0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        kp0 kp0Var = this.b;
                        switch (b) {
                            case 0:
                                w21 bulletin = kp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                lp0 lp0Var = kp0Var.f;
                                if (lp0Var != null) {
                                    lp0Var.a();
                                    return;
                                }
                                return;
                            default:
                                w21 bulletin2 = kp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                lp0 lp0Var2 = kp0Var.f;
                                if (lp0Var2 != null && (file = lp0Var2.d) != null && file.exists()) {
                                    File file2 = lp0Var2.d;
                                    gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u21Var.d = getBulletin();
                }
                setButton(u21Var);
            } else if (i == 2) {
                u21 u21Var2 = new u21(kqbVar, getContext(), true);
                u21Var2.e(sc6.M0(2131753058, null));
                u21Var2.b = new Runnable(this) {
                    public final kp0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        kp0 kp0Var = this.b;
                        switch (b) {
                            case 0:
                                w21 bulletin = kp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                lp0 lp0Var = kp0Var.f;
                                if (lp0Var != null) {
                                    lp0Var.a();
                                    return;
                                }
                                return;
                            default:
                                w21 bulletin2 = kp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                lp0 lp0Var2 = kp0Var.f;
                                if (lp0Var2 != null && (file = lp0Var2.d) != null && file.exists()) {
                                    File file2 = lp0Var2.d;
                                    gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u21Var2.d = getBulletin();
                }
                setButton(u21Var2);
            }
        }
    }

    public final boolean g(lp0 lp0Var) {
        boolean z;
        lp0 lp0Var2 = this.f;
        jp0 jp0Var = this.c;
        if (lp0Var2 != lp0Var) {
            lm lmVar = jp0Var.k;
            jp0Var.h = false;
            lmVar.getClass();
            lmVar.e(true, 0.0f);
            j49 j49Var = jp0Var.l;
            if (j49Var != null) {
                j49Var.x(true);
                jp0Var.l = null;
            }
            lm lmVar2 = jp0Var.i;
            jp0Var.f = false;
            lmVar2.getClass();
            lmVar2.e(true, 0.0f);
        }
        this.f = lp0Var;
        this.d.setText(lp0Var.c);
        boolean c = lp0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = lp0Var.b();
            jp0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            jp0Var.f = z;
            if (z) {
                jp0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            jp0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(sc6.M0(2131753056, null));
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
        } else if (lp0Var.i) {
            w21 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (lp0Var.h) {
                textView.setText(sc6.M0(2131753057, null));
                setButton(2);
                if (!jp0Var.h) {
                    jp0Var.h = true;
                    j49 j49Var2 = new j49(2131623990, gl.M(40.0f), gl.M(40.0f));
                    jp0Var.l = j49Var2;
                    j49Var2.M(jp0Var.a);
                    jp0Var.l.E(true);
                    jp0Var.l.start();
                    jp0Var.g = 1.0f;
                }
                w21 bulletin2 = getBulletin();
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
        ip0 ip0Var = this.b;
        ip0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        ip0Var.e = z;
        if (z) {
            ip0Var.f = i;
        }
        ip0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        ip0 ip0Var = this.b;
        if (ip0Var != null) {
            try {
                ip0Var.a.setColor(pqb.v0(pqb.wj, this.a));
                ip0Var.invalidateSelf();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
