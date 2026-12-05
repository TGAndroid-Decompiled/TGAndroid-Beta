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
public final class iq0 extends p21 {
    public final hvb a;
    public final gq0 b;
    public final hq0 c;
    public final TextView d;
    public final TextView e;
    public jq0 f;
    public int h;

    public iq0(Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.h = 0;
        this.a = hvbVar;
        gq0 gq0Var = new gq0(pl.M(10.0f));
        gq0Var.a.setColor(lvb.v0(lvb.wj, hvbVar));
        this.b = gq0Var;
        setBackground(gq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hq0 hq0Var = new hq0(context, imageView);
        this.c = hq0Var;
        imageView.setImageDrawable(hq0Var);
        addView(imageView, j0f.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = lvb.yj;
        jwb.X(textView, i, hvbVar);
        textView.setTypeface(pl.o());
        TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        jwb.X(m, i, hvbVar);
        linearLayout.addView(m, j0f.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((o21) null);
                return;
            }
            hvb hvbVar = this.a;
            if (i == 1) {
                s31 s31Var = new s31(hvbVar, getContext(), true);
                s31Var.e(ag6.M0(2131753059, null));
                s31Var.b = new Runnable(this) {
                    public final iq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        iq0 iq0Var = this.b;
                        switch (b) {
                            case 0:
                                u31 bulletin = iq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                jq0 jq0Var = iq0Var.f;
                                if (jq0Var != null) {
                                    jq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                u31 bulletin2 = iq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                jq0 jq0Var2 = iq0Var.f;
                                if (jq0Var2 != null && (file = jq0Var2.d) != null && file.exists()) {
                                    File file2 = jq0Var2.d;
                                    pl.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    s31Var.d = getBulletin();
                }
                setButton(s31Var);
            } else if (i == 2) {
                s31 s31Var2 = new s31(hvbVar, getContext(), true);
                s31Var2.e(ag6.M0(2131753058, null));
                s31Var2.b = new Runnable(this) {
                    public final iq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        iq0 iq0Var = this.b;
                        switch (b) {
                            case 0:
                                u31 bulletin = iq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                jq0 jq0Var = iq0Var.f;
                                if (jq0Var != null) {
                                    jq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                u31 bulletin2 = iq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                jq0 jq0Var2 = iq0Var.f;
                                if (jq0Var2 != null && (file = jq0Var2.d) != null && file.exists()) {
                                    File file2 = jq0Var2.d;
                                    pl.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    s31Var2.d = getBulletin();
                }
                setButton(s31Var2);
            }
        }
    }

    public final boolean g(jq0 jq0Var) {
        boolean z;
        jq0 jq0Var2 = this.f;
        hq0 hq0Var = this.c;
        if (jq0Var2 != jq0Var) {
            um umVar = hq0Var.k;
            hq0Var.h = false;
            umVar.getClass();
            umVar.e(true, 0.0f);
            u89 u89Var = hq0Var.l;
            if (u89Var != null) {
                u89Var.y(true);
                hq0Var.l = null;
            }
            um umVar2 = hq0Var.i;
            hq0Var.f = false;
            umVar2.getClass();
            umVar2.e(true, 0.0f);
        }
        this.f = jq0Var;
        this.d.setText(jq0Var.c);
        boolean c = jq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = jq0Var.b();
            hq0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            hq0Var.f = z;
            if (z) {
                hq0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            hq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(ag6.M0(2131753056, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(pl.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(pl.j0(((Long) obj).longValue(), false, false) + " / " + pl.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (jq0Var.i) {
            u31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (jq0Var.h) {
                textView.setText(ag6.M0(2131753057, null));
                setButton(2);
                if (!hq0Var.h) {
                    hq0Var.h = true;
                    u89 u89Var2 = new u89(2131623990, pl.M(40.0f), pl.M(40.0f));
                    hq0Var.l = u89Var2;
                    u89Var2.N(hq0Var.a);
                    hq0Var.l.F(true);
                    hq0Var.l.start();
                    hq0Var.g = 1.0f;
                }
                u31 bulletin2 = getBulletin();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        gq0 gq0Var = this.b;
        gq0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        gq0Var.e = z;
        if (z) {
            gq0Var.f = i;
        }
        gq0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        gq0 gq0Var = this.b;
        if (gq0Var != null) {
            try {
                gq0Var.a.setColor(lvb.v0(lvb.wj, this.a));
                gq0Var.invalidateSelf();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
