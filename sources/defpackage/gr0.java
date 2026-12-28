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
public final class gr0 extends j31 {
    public final wie a;
    public final er0 b;
    public final fr0 c;
    public final TextView d;
    public final TextView e;
    public hr0 f;
    public int h;

    public gr0(Context context, wie wieVar) {
        super(context, wieVar);
        this.h = 0;
        this.a = wieVar;
        er0 er0Var = new er0(nm.M(10.0f));
        er0Var.a.setColor(aje.u0(aje.oj, wieVar));
        this.b = er0Var;
        setBackground(er0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fr0 fr0Var = new fr0(context, imageView);
        this.c = fr0Var;
        imageView.setImageDrawable(fr0Var);
        addView(imageView, nqh.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = aje.qj;
        cke.X(textView, i, wieVar);
        textView.setTypeface(nm.o());
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        cke.X(l, i, wieVar);
        linearLayout.addView(l, nqh.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((i31) null);
                return;
            }
            wie wieVar = this.a;
            if (i == 1) {
                l41 l41Var = new l41(wieVar, getContext(), true);
                l41Var.e(ki6.M0(2131753029, null));
                l41Var.b = new Runnable(this) {
                    public final gr0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        gr0 gr0Var = this.b;
                        switch (b) {
                            case 0:
                                n41 bulletin = gr0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                hr0 hr0Var = gr0Var.f;
                                if (hr0Var != null) {
                                    hr0Var.a();
                                    return;
                                }
                                return;
                            default:
                                n41 bulletin2 = gr0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                hr0 hr0Var2 = gr0Var.f;
                                if (hr0Var2 != null && (file = hr0Var2.d) != null && file.exists()) {
                                    File file2 = hr0Var2.d;
                                    nm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    l41Var.d = getBulletin();
                }
                setButton(l41Var);
            } else if (i == 2) {
                l41 l41Var2 = new l41(wieVar, getContext(), true);
                l41Var2.e(ki6.M0(2131753028, null));
                l41Var2.b = new Runnable(this) {
                    public final gr0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        gr0 gr0Var = this.b;
                        switch (b) {
                            case 0:
                                n41 bulletin = gr0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                hr0 hr0Var = gr0Var.f;
                                if (hr0Var != null) {
                                    hr0Var.a();
                                    return;
                                }
                                return;
                            default:
                                n41 bulletin2 = gr0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                hr0 hr0Var2 = gr0Var.f;
                                if (hr0Var2 != null && (file = hr0Var2.d) != null && file.exists()) {
                                    File file2 = hr0Var2.d;
                                    nm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    l41Var2.d = getBulletin();
                }
                setButton(l41Var2);
            }
        }
    }

    public final boolean g(hr0 hr0Var) {
        boolean z;
        hr0 hr0Var2 = this.f;
        fr0 fr0Var = this.c;
        if (hr0Var2 != hr0Var) {
            sn snVar = fr0Var.k;
            fr0Var.h = false;
            snVar.getClass();
            snVar.f(true, 0.0f);
            pa9 pa9Var = fr0Var.l;
            if (pa9Var != null) {
                pa9Var.y(true);
                fr0Var.l = null;
            }
            sn snVar2 = fr0Var.i;
            fr0Var.f = false;
            snVar2.getClass();
            snVar2.f(true, 0.0f);
        }
        this.f = hr0Var;
        this.d.setText(hr0Var.c);
        boolean c = hr0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = hr0Var.b();
            fr0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            fr0Var.f = z;
            if (z) {
                fr0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            fr0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(ki6.M0(2131753026, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(nm.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(nm.j0(((Long) obj).longValue(), false, false) + " / " + nm.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (hr0Var.i) {
            n41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (hr0Var.h) {
                textView.setText(ki6.M0(2131753027, null));
                setButton(2);
                if (!fr0Var.h) {
                    fr0Var.h = true;
                    pa9 pa9Var2 = new pa9(2131623990, nm.M(40.0f), nm.M(40.0f));
                    fr0Var.l = pa9Var2;
                    pa9Var2.N(fr0Var.a);
                    fr0Var.l.F(true);
                    fr0Var.l.start();
                    fr0Var.g = 1.0f;
                }
                n41 bulletin2 = getBulletin();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        er0 er0Var = this.b;
        er0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        er0Var.e = z;
        if (z) {
            er0Var.f = i;
        }
        er0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        er0 er0Var = this.b;
        if (er0Var != null) {
            try {
                er0Var.a.setColor(aje.u0(aje.oj, this.a));
                er0Var.invalidateSelf();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
