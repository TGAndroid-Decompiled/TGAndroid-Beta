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
public final class rq0 extends w21 {
    public final k0c a;
    public final pq0 b;
    public final qq0 c;
    public final TextView d;
    public final TextView e;
    public sq0 f;
    public int h;

    public rq0(Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.h = 0;
        this.a = k0cVar;
        pq0 pq0Var = new pq0(bm.M(10.0f));
        pq0Var.a.setColor(p0c.u0(p0c.oj, k0cVar));
        this.b = pq0Var;
        setBackground(pq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qq0 qq0Var = new qq0(context, imageView);
        this.c = qq0Var;
        imageView.setImageDrawable(qq0Var);
        addView(imageView, o6f.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = p0c.qj;
        r1c.X(textView, i, k0cVar);
        textView.setTypeface(bm.o());
        TextView j = nu9.j(linearLayout, textView, o6f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = j;
        j.setTextSize(1, 13.0f);
        r1c.X(j, i, k0cVar);
        linearLayout.addView(j, o6f.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((v21) null);
                return;
            }
            k0c k0cVar = this.a;
            if (i == 1) {
                z31 z31Var = new z31(k0cVar, getContext(), true);
                z31Var.e(wi6.M0(2131753061, null));
                z31Var.b = new Runnable(this) {
                    public final rq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        rq0 rq0Var = this.b;
                        switch (b) {
                            case 0:
                                b41 bulletin = rq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                sq0 sq0Var = rq0Var.f;
                                if (sq0Var != null) {
                                    sq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                b41 bulletin2 = rq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                sq0 sq0Var2 = rq0Var.f;
                                if (sq0Var2 != null && (file = sq0Var2.d) != null && file.exists()) {
                                    File file2 = sq0Var2.d;
                                    bm.w2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    z31Var.d = getBulletin();
                }
                setButton(z31Var);
            } else if (i == 2) {
                z31 z31Var2 = new z31(k0cVar, getContext(), true);
                z31Var2.e(wi6.M0(2131753060, null));
                z31Var2.b = new Runnable(this) {
                    public final rq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        rq0 rq0Var = this.b;
                        switch (b) {
                            case 0:
                                b41 bulletin = rq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                sq0 sq0Var = rq0Var.f;
                                if (sq0Var != null) {
                                    sq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                b41 bulletin2 = rq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                sq0 sq0Var2 = rq0Var.f;
                                if (sq0Var2 != null && (file = sq0Var2.d) != null && file.exists()) {
                                    File file2 = sq0Var2.d;
                                    bm.w2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    z31Var2.d = getBulletin();
                }
                setButton(z31Var2);
            }
        }
    }

    public final boolean g(sq0 sq0Var) {
        boolean z;
        sq0 sq0Var2 = this.f;
        qq0 qq0Var = this.c;
        if (sq0Var2 != sq0Var) {
            gn gnVar = qq0Var.k;
            qq0Var.h = false;
            gnVar.getClass();
            gnVar.f(true, 0.0f);
            cd9 cd9Var = qq0Var.l;
            if (cd9Var != null) {
                cd9Var.y(true);
                qq0Var.l = null;
            }
            gn gnVar2 = qq0Var.i;
            qq0Var.f = false;
            gnVar2.getClass();
            gnVar2.f(true, 0.0f);
        }
        this.f = sq0Var;
        this.d.setText(sq0Var.c);
        boolean c = sq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = sq0Var.b();
            qq0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            qq0Var.f = z;
            if (z) {
                qq0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            qq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(wi6.M0(2131753058, null));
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
        } else if (sq0Var.i) {
            b41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (sq0Var.h) {
                textView.setText(wi6.M0(2131753059, null));
                setButton(2);
                if (!qq0Var.h) {
                    qq0Var.h = true;
                    cd9 cd9Var2 = new cd9(2131623990, bm.M(40.0f), bm.M(40.0f));
                    qq0Var.l = cd9Var2;
                    cd9Var2.N(qq0Var.a);
                    qq0Var.l.F(true);
                    qq0Var.l.start();
                    qq0Var.g = 1.0f;
                }
                b41 bulletin2 = getBulletin();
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
        pq0 pq0Var = this.b;
        pq0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        pq0Var.e = z;
        if (z) {
            pq0Var.f = i;
        }
        pq0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        pq0 pq0Var = this.b;
        if (pq0Var != null) {
            try {
                pq0Var.a.setColor(p0c.u0(p0c.oj, this.a));
                pq0Var.invalidateSelf();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
