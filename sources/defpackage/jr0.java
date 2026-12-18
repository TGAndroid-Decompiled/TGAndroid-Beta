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
public final class jr0 extends r31 {
    public final f6c a;
    public final hr0 b;
    public final ir0 c;
    public final TextView d;
    public final TextView e;
    public kr0 f;
    public int h;

    public jr0(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.h = 0;
        this.a = f6cVar;
        hr0 hr0Var = new hr0(cm.M(10.0f));
        hr0Var.a.setColor(j6c.u0(j6c.oj, f6cVar));
        this.b = hr0Var;
        setBackground(hr0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ir0 ir0Var = new ir0(context, imageView);
        this.c = ir0Var;
        imageView.setImageDrawable(ir0Var);
        addView(imageView, zdf.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = j6c.qj;
        m7c.X(textView, i, f6cVar);
        textView.setTypeface(cm.o());
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        m7c.X(m, i, f6cVar);
        linearLayout.addView(m, zdf.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((q31) null);
                return;
            }
            f6c f6cVar = this.a;
            if (i == 1) {
                u41 u41Var = new u41(f6cVar, getContext(), true);
                u41Var.e(on6.M0(2131753061, null));
                u41Var.b = new Runnable(this) {
                    public final jr0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        jr0 jr0Var = this.b;
                        switch (b) {
                            case 0:
                                w41 bulletin = jr0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                kr0 kr0Var = jr0Var.f;
                                if (kr0Var != null) {
                                    kr0Var.a();
                                    return;
                                }
                                return;
                            default:
                                w41 bulletin2 = jr0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                kr0 kr0Var2 = jr0Var.f;
                                if (kr0Var2 != null && (file = kr0Var2.d) != null && file.exists()) {
                                    File file2 = kr0Var2.d;
                                    cm.v2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u41Var.d = getBulletin();
                }
                setButton(u41Var);
            } else if (i == 2) {
                u41 u41Var2 = new u41(f6cVar, getContext(), true);
                u41Var2.e(on6.M0(2131753060, null));
                u41Var2.b = new Runnable(this) {
                    public final jr0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        jr0 jr0Var = this.b;
                        switch (b) {
                            case 0:
                                w41 bulletin = jr0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                kr0 kr0Var = jr0Var.f;
                                if (kr0Var != null) {
                                    kr0Var.a();
                                    return;
                                }
                                return;
                            default:
                                w41 bulletin2 = jr0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                kr0 kr0Var2 = jr0Var.f;
                                if (kr0Var2 != null && (file = kr0Var2.d) != null && file.exists()) {
                                    File file2 = kr0Var2.d;
                                    cm.v2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u41Var2.d = getBulletin();
                }
                setButton(u41Var2);
            }
        }
    }

    public final boolean g(kr0 kr0Var) {
        boolean z;
        kr0 kr0Var2 = this.f;
        ir0 ir0Var = this.c;
        if (kr0Var2 != kr0Var) {
            hn hnVar = ir0Var.k;
            ir0Var.h = false;
            hnVar.getClass();
            hnVar.e(true, 0.0f);
            bi9 bi9Var = ir0Var.l;
            if (bi9Var != null) {
                bi9Var.y(true);
                ir0Var.l = null;
            }
            hn hnVar2 = ir0Var.i;
            ir0Var.f = false;
            hnVar2.getClass();
            hnVar2.e(true, 0.0f);
        }
        this.f = kr0Var;
        this.d.setText(kr0Var.c);
        boolean c = kr0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = kr0Var.b();
            ir0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            ir0Var.f = z;
            if (z) {
                ir0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            ir0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(on6.M0(2131753058, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(cm.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(cm.j0(((Long) obj).longValue(), false, false) + " / " + cm.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (kr0Var.i) {
            w41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (kr0Var.h) {
                textView.setText(on6.M0(2131753059, null));
                setButton(2);
                if (!ir0Var.h) {
                    ir0Var.h = true;
                    bi9 bi9Var2 = new bi9(2131623990, cm.M(40.0f), cm.M(40.0f));
                    ir0Var.l = bi9Var2;
                    bi9Var2.N(ir0Var.a);
                    ir0Var.l.F(true);
                    ir0Var.l.start();
                    ir0Var.g = 1.0f;
                }
                w41 bulletin2 = getBulletin();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        hr0 hr0Var = this.b;
        hr0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hr0Var.e = z;
        if (z) {
            hr0Var.f = i;
        }
        hr0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        hr0 hr0Var = this.b;
        if (hr0Var != null) {
            try {
                hr0Var.a.setColor(j6c.u0(j6c.oj, this.a));
                hr0Var.invalidateSelf();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
