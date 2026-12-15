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
public final class tq0 extends z21 {
    public final ayb a;
    public final rq0 b;
    public final sq0 c;
    public final TextView d;
    public final TextView e;
    public uq0 f;
    public int h;

    public tq0(Context context, ayb aybVar) {
        super(context, aybVar);
        this.h = 0;
        this.a = aybVar;
        rq0 rq0Var = new rq0(bm.M(10.0f));
        rq0Var.a.setColor(eyb.u0(eyb.oj, aybVar));
        this.b = rq0Var;
        setBackground(rq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        sq0 sq0Var = new sq0(context, imageView);
        this.c = sq0Var;
        imageView.setImageDrawable(sq0Var);
        addView(imageView, j3f.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = eyb.qj;
        gzb.X(textView, i, aybVar);
        textView.setTypeface(bm.o());
        TextView m = dt8.m(linearLayout, textView, j3f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        gzb.X(m, i, aybVar);
        linearLayout.addView(m, j3f.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((y21) null);
                return;
            }
            ayb aybVar = this.a;
            if (i == 1) {
                c41 c41Var = new c41(aybVar, getContext(), true);
                c41Var.e(ii6.M0(2131753061, null));
                c41Var.b = new Runnable(this) {
                    public final tq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        tq0 tq0Var = this.b;
                        switch (b) {
                            case 0:
                                e41 bulletin = tq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                uq0 uq0Var = tq0Var.f;
                                if (uq0Var != null) {
                                    uq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                e41 bulletin2 = tq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                uq0 uq0Var2 = tq0Var.f;
                                if (uq0Var2 != null && (file = uq0Var2.d) != null && file.exists()) {
                                    File file2 = uq0Var2.d;
                                    bm.v2(file2, file2.getName(), null, LaunchActivity.I1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    c41Var.d = getBulletin();
                }
                setButton(c41Var);
            } else if (i == 2) {
                c41 c41Var2 = new c41(aybVar, getContext(), true);
                c41Var2.e(ii6.M0(2131753060, null));
                c41Var2.b = new Runnable(this) {
                    public final tq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        tq0 tq0Var = this.b;
                        switch (b) {
                            case 0:
                                e41 bulletin = tq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                uq0 uq0Var = tq0Var.f;
                                if (uq0Var != null) {
                                    uq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                e41 bulletin2 = tq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                uq0 uq0Var2 = tq0Var.f;
                                if (uq0Var2 != null && (file = uq0Var2.d) != null && file.exists()) {
                                    File file2 = uq0Var2.d;
                                    bm.v2(file2, file2.getName(), null, LaunchActivity.I1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    c41Var2.d = getBulletin();
                }
                setButton(c41Var2);
            }
        }
    }

    public final boolean g(uq0 uq0Var) {
        boolean z;
        uq0 uq0Var2 = this.f;
        sq0 sq0Var = this.c;
        if (uq0Var2 != uq0Var) {
            gn gnVar = sq0Var.k;
            sq0Var.h = false;
            gnVar.getClass();
            gnVar.e(true, 0.0f);
            eb9 eb9Var = sq0Var.l;
            if (eb9Var != null) {
                eb9Var.y(true);
                sq0Var.l = null;
            }
            gn gnVar2 = sq0Var.i;
            sq0Var.f = false;
            gnVar2.getClass();
            gnVar2.e(true, 0.0f);
        }
        this.f = uq0Var;
        this.d.setText(uq0Var.c);
        boolean c = uq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = uq0Var.b();
            sq0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            sq0Var.f = z;
            if (z) {
                sq0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            sq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(ii6.M0(2131753058, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(bm.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(bm.j0(((Long) obj).longValue(), false, false) + " / " + bm.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (uq0Var.i) {
            e41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (uq0Var.h) {
                textView.setText(ii6.M0(2131753059, null));
                setButton(2);
                if (!sq0Var.h) {
                    sq0Var.h = true;
                    eb9 eb9Var2 = new eb9(2131623990, bm.M(40.0f), bm.M(40.0f));
                    sq0Var.l = eb9Var2;
                    eb9Var2.N(sq0Var.a);
                    sq0Var.l.F(true);
                    sq0Var.l.start();
                    sq0Var.g = 1.0f;
                }
                e41 bulletin2 = getBulletin();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        rq0 rq0Var = this.b;
        rq0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        rq0Var.e = z;
        if (z) {
            rq0Var.f = i;
        }
        rq0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        rq0 rq0Var = this.b;
        if (rq0Var != null) {
            try {
                rq0Var.a.setColor(eyb.u0(eyb.oj, this.a));
                rq0Var.invalidateSelf();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
