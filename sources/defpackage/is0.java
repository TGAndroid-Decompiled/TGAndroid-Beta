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
public final class is0 extends p41 {
    public final z6c a;
    public final gs0 b;
    public final hs0 c;
    public final TextView d;
    public final TextView e;
    public js0 f;
    public int h;

    public is0(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.h = 0;
        this.a = z6cVar;
        gs0 gs0Var = new gs0(cn.M(10.0f));
        gs0Var.a.setColor(d7c.u0(d7c.oj, z6cVar));
        this.b = gs0Var;
        setBackground(gs0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hs0 hs0Var = new hs0(context, imageView);
        this.c = hs0Var;
        imageView.setImageDrawable(hs0Var);
        addView(imageView, eff.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = d7c.qj;
        f8c.X(textView, i, z6cVar);
        textView.setTypeface(cn.o());
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        f8c.X(l, i, z6cVar);
        linearLayout.addView(l, eff.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((o41) null);
                return;
            }
            z6c z6cVar = this.a;
            if (i == 1) {
                s51 s51Var = new s51(z6cVar, getContext(), true);
                s51Var.e(uo6.M0(2131753029, null));
                s51Var.b = new Runnable(this) {
                    public final is0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        is0 is0Var = this.b;
                        switch (b) {
                            case 0:
                                u51 bulletin = is0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                js0 js0Var = is0Var.f;
                                if (js0Var != null) {
                                    js0Var.a();
                                    return;
                                }
                                return;
                            default:
                                u51 bulletin2 = is0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                js0 js0Var2 = is0Var.f;
                                if (js0Var2 != null && (file = js0Var2.d) != null && file.exists()) {
                                    File file2 = js0Var2.d;
                                    cn.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    s51Var.d = getBulletin();
                }
                setButton(s51Var);
            } else if (i == 2) {
                s51 s51Var2 = new s51(z6cVar, getContext(), true);
                s51Var2.e(uo6.M0(2131753028, null));
                s51Var2.b = new Runnable(this) {
                    public final is0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        is0 is0Var = this.b;
                        switch (b) {
                            case 0:
                                u51 bulletin = is0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                js0 js0Var = is0Var.f;
                                if (js0Var != null) {
                                    js0Var.a();
                                    return;
                                }
                                return;
                            default:
                                u51 bulletin2 = is0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                js0 js0Var2 = is0Var.f;
                                if (js0Var2 != null && (file = js0Var2.d) != null && file.exists()) {
                                    File file2 = js0Var2.d;
                                    cn.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    s51Var2.d = getBulletin();
                }
                setButton(s51Var2);
            }
        }
    }

    public final boolean g(js0 js0Var) {
        boolean z;
        js0 js0Var2 = this.f;
        hs0 hs0Var = this.c;
        if (js0Var2 != js0Var) {
            io ioVar = hs0Var.k;
            hs0Var.h = false;
            ioVar.getClass();
            ioVar.f(true, 0.0f);
            vi9 vi9Var = hs0Var.l;
            if (vi9Var != null) {
                vi9Var.y(true);
                hs0Var.l = null;
            }
            io ioVar2 = hs0Var.i;
            hs0Var.f = false;
            ioVar2.getClass();
            ioVar2.f(true, 0.0f);
        }
        this.f = js0Var;
        this.d.setText(js0Var.c);
        boolean c = js0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = js0Var.b();
            hs0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            hs0Var.f = z;
            if (z) {
                hs0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            hs0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(uo6.M0(2131753026, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(cn.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(cn.j0(((Long) obj).longValue(), false, false) + " / " + cn.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (js0Var.i) {
            u51 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (js0Var.h) {
                textView.setText(uo6.M0(2131753027, null));
                setButton(2);
                if (!hs0Var.h) {
                    hs0Var.h = true;
                    vi9 vi9Var2 = new vi9(2131623990, cn.M(40.0f), cn.M(40.0f));
                    hs0Var.l = vi9Var2;
                    vi9Var2.N(hs0Var.a);
                    hs0Var.l.F(true);
                    hs0Var.l.start();
                    hs0Var.g = 1.0f;
                }
                u51 bulletin2 = getBulletin();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        gs0 gs0Var = this.b;
        gs0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        gs0Var.e = z;
        if (z) {
            gs0Var.f = i;
        }
        gs0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        gs0 gs0Var = this.b;
        if (gs0Var != null) {
            try {
                gs0Var.a.setColor(d7c.u0(d7c.oj, this.a));
                gs0Var.invalidateSelf();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
