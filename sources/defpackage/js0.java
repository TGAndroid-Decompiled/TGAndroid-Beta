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
public final class js0 extends r41 {
    public final h8c a;
    public final hs0 b;
    public final is0 c;
    public final TextView d;
    public final TextView e;
    public ks0 f;
    public int h;

    public js0(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.h = 0;
        this.a = h8cVar;
        hs0 hs0Var = new hs0(cn.M(10.0f));
        hs0Var.a.setColor(l8c.u0(l8c.oj, h8cVar));
        this.b = hs0Var;
        setBackground(hs0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        is0 is0Var = new is0(context, imageView);
        this.c = is0Var;
        imageView.setImageDrawable(is0Var);
        addView(imageView, mgf.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = l8c.qj;
        n9c.X(textView, i, h8cVar);
        textView.setTypeface(cn.o());
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        n9c.X(l, i, h8cVar);
        linearLayout.addView(l, mgf.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((q41) null);
                return;
            }
            h8c h8cVar = this.a;
            if (i == 1) {
                u51 u51Var = new u51(h8cVar, getContext(), true);
                u51Var.e(xo6.M0(2131753029, null));
                u51Var.b = new Runnable(this) {
                    public final js0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        js0 js0Var = this.b;
                        switch (b) {
                            case 0:
                                w51 bulletin = js0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                ks0 ks0Var = js0Var.f;
                                if (ks0Var != null) {
                                    ks0Var.a();
                                    return;
                                }
                                return;
                            default:
                                w51 bulletin2 = js0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                ks0 ks0Var2 = js0Var.f;
                                if (ks0Var2 != null && (file = ks0Var2.d) != null && file.exists()) {
                                    File file2 = ks0Var2.d;
                                    cn.w2(file2, file2.getName(), null, LaunchActivity.O1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u51Var.d = getBulletin();
                }
                setButton(u51Var);
            } else if (i == 2) {
                u51 u51Var2 = new u51(h8cVar, getContext(), true);
                u51Var2.e(xo6.M0(2131753028, null));
                u51Var2.b = new Runnable(this) {
                    public final js0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        js0 js0Var = this.b;
                        switch (b) {
                            case 0:
                                w51 bulletin = js0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                ks0 ks0Var = js0Var.f;
                                if (ks0Var != null) {
                                    ks0Var.a();
                                    return;
                                }
                                return;
                            default:
                                w51 bulletin2 = js0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                ks0 ks0Var2 = js0Var.f;
                                if (ks0Var2 != null && (file = ks0Var2.d) != null && file.exists()) {
                                    File file2 = ks0Var2.d;
                                    cn.w2(file2, file2.getName(), null, LaunchActivity.O1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u51Var2.d = getBulletin();
                }
                setButton(u51Var2);
            }
        }
    }

    public final boolean g(ks0 ks0Var) {
        boolean z;
        ks0 ks0Var2 = this.f;
        is0 is0Var = this.c;
        if (ks0Var2 != ks0Var) {
            io ioVar = is0Var.k;
            is0Var.h = false;
            ioVar.getClass();
            ioVar.f(true, 0.0f);
            vj9 vj9Var = is0Var.l;
            if (vj9Var != null) {
                vj9Var.y(true);
                is0Var.l = null;
            }
            io ioVar2 = is0Var.i;
            is0Var.f = false;
            ioVar2.getClass();
            ioVar2.f(true, 0.0f);
        }
        this.f = ks0Var;
        this.d.setText(ks0Var.c);
        boolean c = ks0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = ks0Var.b();
            is0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            is0Var.f = z;
            if (z) {
                is0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            is0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(xo6.M0(2131753026, null));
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
        } else if (ks0Var.i) {
            w51 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (ks0Var.h) {
                textView.setText(xo6.M0(2131753027, null));
                setButton(2);
                if (!is0Var.h) {
                    is0Var.h = true;
                    vj9 vj9Var2 = new vj9(2131623990, cn.M(40.0f), cn.M(40.0f));
                    is0Var.l = vj9Var2;
                    vj9Var2.N(is0Var.a);
                    is0Var.l.F(true);
                    is0Var.l.start();
                    is0Var.g = 1.0f;
                }
                w51 bulletin2 = getBulletin();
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
        hs0 hs0Var = this.b;
        hs0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hs0Var.e = z;
        if (z) {
            hs0Var.f = i;
        }
        hs0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        hs0 hs0Var = this.b;
        if (hs0Var != null) {
            try {
                hs0Var.a.setColor(l8c.u0(l8c.oj, this.a));
                hs0Var.invalidateSelf();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
