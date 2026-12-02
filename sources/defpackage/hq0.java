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
public final class hq0 extends o21 {
    public final stb a;
    public final fq0 b;
    public final gq0 c;
    public final TextView d;
    public final TextView e;
    public iq0 f;
    public int h;

    public hq0(Context context, stb stbVar) {
        super(context, stbVar);
        this.h = 0;
        this.a = stbVar;
        fq0 fq0Var = new fq0(ol.M(10.0f));
        fq0Var.a.setColor(xtb.v0(xtb.wj, stbVar));
        this.b = fq0Var;
        setBackground(fq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gq0 gq0Var = new gq0(context, imageView);
        this.c = gq0Var;
        imageView.setImageDrawable(gq0Var);
        addView(imageView, tye.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = xtb.yj;
        vub.X(textView, i, stbVar);
        textView.setTypeface(ol.o());
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        vub.X(m, i, stbVar);
        linearLayout.addView(m, tye.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((n21) null);
                return;
            }
            stb stbVar = this.a;
            if (i == 1) {
                r31 r31Var = new r31(stbVar, getContext(), true);
                r31Var.e(pf6.M0(2131753059, null));
                r31Var.b = new Runnable(this) {
                    public final hq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        hq0 hq0Var = this.b;
                        switch (b) {
                            case 0:
                                t31 bulletin = hq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                iq0 iq0Var = hq0Var.f;
                                if (iq0Var != null) {
                                    iq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                t31 bulletin2 = hq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                iq0 iq0Var2 = hq0Var.f;
                                if (iq0Var2 != null && (file = iq0Var2.d) != null && file.exists()) {
                                    File file2 = iq0Var2.d;
                                    ol.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    r31Var.d = getBulletin();
                }
                setButton(r31Var);
            } else if (i == 2) {
                r31 r31Var2 = new r31(stbVar, getContext(), true);
                r31Var2.e(pf6.M0(2131753058, null));
                r31Var2.b = new Runnable(this) {
                    public final hq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        hq0 hq0Var = this.b;
                        switch (b) {
                            case 0:
                                t31 bulletin = hq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                iq0 iq0Var = hq0Var.f;
                                if (iq0Var != null) {
                                    iq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                t31 bulletin2 = hq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                iq0 iq0Var2 = hq0Var.f;
                                if (iq0Var2 != null && (file = iq0Var2.d) != null && file.exists()) {
                                    File file2 = iq0Var2.d;
                                    ol.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    r31Var2.d = getBulletin();
                }
                setButton(r31Var2);
            }
        }
    }

    public final boolean g(iq0 iq0Var) {
        boolean z;
        iq0 iq0Var2 = this.f;
        gq0 gq0Var = this.c;
        if (iq0Var2 != iq0Var) {
            tm tmVar = gq0Var.k;
            gq0Var.h = false;
            tmVar.getClass();
            tmVar.e(true, 0.0f);
            l79 l79Var = gq0Var.l;
            if (l79Var != null) {
                l79Var.x(true);
                gq0Var.l = null;
            }
            tm tmVar2 = gq0Var.i;
            gq0Var.f = false;
            tmVar2.getClass();
            tmVar2.e(true, 0.0f);
        }
        this.f = iq0Var;
        this.d.setText(iq0Var.c);
        boolean c = iq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = iq0Var.b();
            gq0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            gq0Var.f = z;
            if (z) {
                gq0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            gq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(pf6.M0(2131753056, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(ol.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(ol.j0(((Long) obj).longValue(), false, false) + " / " + ol.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (iq0Var.i) {
            t31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (iq0Var.h) {
                textView.setText(pf6.M0(2131753057, null));
                setButton(2);
                if (!gq0Var.h) {
                    gq0Var.h = true;
                    l79 l79Var2 = new l79(2131623990, ol.M(40.0f), ol.M(40.0f));
                    gq0Var.l = l79Var2;
                    l79Var2.M(gq0Var.a);
                    gq0Var.l.E(true);
                    gq0Var.l.start();
                    gq0Var.g = 1.0f;
                }
                t31 bulletin2 = getBulletin();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        fq0 fq0Var = this.b;
        fq0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        fq0Var.e = z;
        if (z) {
            fq0Var.f = i;
        }
        fq0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        fq0 fq0Var = this.b;
        if (fq0Var != null) {
            try {
                fq0Var.a.setColor(xtb.v0(xtb.wj, this.a));
                fq0Var.invalidateSelf();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
