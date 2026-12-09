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
public final class sq0 extends z21 {
    public final iwb a;
    public final qq0 b;
    public final rq0 c;
    public final TextView d;
    public final TextView e;
    public tq0 f;
    public int h;

    public sq0(Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.h = 0;
        this.a = iwbVar;
        qq0 qq0Var = new qq0(bm.M(10.0f));
        qq0Var.a.setColor(nwb.w0(nwb.uj, iwbVar));
        this.b = qq0Var;
        setBackground(qq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        rq0 rq0Var = new rq0(context, imageView);
        this.c = rq0Var;
        imageView.setImageDrawable(rq0Var);
        addView(imageView, k1f.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = nwb.wj;
        lxb.X(textView, i, iwbVar);
        textView.setTypeface(bm.o());
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        lxb.X(m, i, iwbVar);
        linearLayout.addView(m, k1f.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((y21) null);
                return;
            }
            iwb iwbVar = this.a;
            if (i == 1) {
                c41 c41Var = new c41(iwbVar, getContext(), true);
                c41Var.e(kh6.M0(2131753060, null));
                c41Var.b = new Runnable(this) {
                    public final sq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        sq0 sq0Var = this.b;
                        switch (b) {
                            case 0:
                                e41 bulletin = sq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                tq0 tq0Var = sq0Var.f;
                                if (tq0Var != null) {
                                    tq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                e41 bulletin2 = sq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                tq0 tq0Var2 = sq0Var.f;
                                if (tq0Var2 != null && (file = tq0Var2.d) != null && file.exists()) {
                                    File file2 = tq0Var2.d;
                                    bm.v2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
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
                c41 c41Var2 = new c41(iwbVar, getContext(), true);
                c41Var2.e(kh6.M0(2131753059, null));
                c41Var2.b = new Runnable(this) {
                    public final sq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        sq0 sq0Var = this.b;
                        switch (b) {
                            case 0:
                                e41 bulletin = sq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                tq0 tq0Var = sq0Var.f;
                                if (tq0Var != null) {
                                    tq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                e41 bulletin2 = sq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                tq0 tq0Var2 = sq0Var.f;
                                if (tq0Var2 != null && (file = tq0Var2.d) != null && file.exists()) {
                                    File file2 = tq0Var2.d;
                                    bm.v2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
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

    public final boolean g(tq0 tq0Var) {
        boolean z;
        tq0 tq0Var2 = this.f;
        rq0 rq0Var = this.c;
        if (tq0Var2 != tq0Var) {
            gn gnVar = rq0Var.k;
            rq0Var.h = false;
            gnVar.getClass();
            gnVar.e(true, 0.0f);
            ia9 ia9Var = rq0Var.l;
            if (ia9Var != null) {
                ia9Var.y(true);
                rq0Var.l = null;
            }
            gn gnVar2 = rq0Var.i;
            rq0Var.f = false;
            gnVar2.getClass();
            gnVar2.e(true, 0.0f);
        }
        this.f = tq0Var;
        this.d.setText(tq0Var.c);
        boolean c = tq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = tq0Var.b();
            rq0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            rq0Var.f = z;
            if (z) {
                rq0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            rq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(kh6.M0(2131753057, null));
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
        } else if (tq0Var.i) {
            e41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (tq0Var.h) {
                textView.setText(kh6.M0(2131753058, null));
                setButton(2);
                if (!rq0Var.h) {
                    rq0Var.h = true;
                    ia9 ia9Var2 = new ia9(2131623990, bm.M(40.0f), bm.M(40.0f));
                    rq0Var.l = ia9Var2;
                    ia9Var2.N(rq0Var.a);
                    rq0Var.l.F(true);
                    rq0Var.l.start();
                    rq0Var.g = 1.0f;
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
        qq0 qq0Var = this.b;
        qq0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        qq0Var.e = z;
        if (z) {
            qq0Var.f = i;
        }
        qq0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        qq0 qq0Var = this.b;
        if (qq0Var != null) {
            try {
                qq0Var.a.setColor(nwb.w0(nwb.uj, this.a));
                qq0Var.invalidateSelf();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
