package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class pg2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final ng2 f;
    public final int g;
    public o8 h;
    public final og2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public pg2(Context context, int i, d09 d09Var, boolean z, final og2 og2Var, krd krdVar) {
        int i2;
        this.g = i;
        this.i = og2Var;
        if (z) {
            i2 = 2131232595;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, krdVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a0 = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (d09Var != null) {
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, qo6.M0(2131753710, null), false, krdVar);
            this.a = c;
            c.setOnClickListener(new p90(d09Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232418, qo6.M0(2131744802, null), false, krdVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final pg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        return;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        return;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        return;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        return;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        return;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        return;
                }
            }
        });
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, qo6.M0(2131747945, null), false, krdVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final pg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        return;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        return;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        return;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        return;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        return;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        return;
                }
            }
        });
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, qo6.M0(2131747945, null), false, krdVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final pg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        return;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        return;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        return;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        return;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        return;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232273, qo6.M0(2131747942, null), false, krdVar).setOnClickListener(new mg2(this, context, krdVar, i, og2Var, (byte) 0));
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, qo6.M0(2131747482, null), false, krdVar).setOnClickListener(new View.OnClickListener(this) {
            public final pg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        return;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        return;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        return;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        return;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        return;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        return;
                }
            }
        });
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, krdVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final pg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        return;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        return;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        return;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        return;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        return;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        qsd.h(ord.B8, krdVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, tzg.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        textView.setTextSize(1, 13.0f);
        qsd.X(textView, ord.y8, krdVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, tzg.o(-2, -2));
        int i3 = ord.C5;
        e4a W = ord.W(ord.u0(i3, krdVar), 0, 6);
        msd M = qsd.M(i3);
        textView.setBackground(W);
        qsd.j(textView, W, null, M, krdVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final pg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        return;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        return;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        return;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        return;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        return;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        return;
                }
            }
        });
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = (i3 - (i4 * 3600)) / 60;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(qo6.M0(2131745254, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(qo6.M0(2131745253, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(qo6.M0(2131745252, null));
        }
        return qo6.a0("MuteForButton", null, 2131747943, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = ord.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() != null && c8Var.getTextView().getCurrentTextColor() == v0) {
            return;
        }
        c8Var.d(v0, v0);
        c8Var.setSelectorColor(ord.q1(0.1f, v0));
    }

    public final void a() {
        o8 o8Var = this.h;
        if (o8Var != null) {
            o8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            ng2 ng2Var = this.f;
            o8 o8Var = new o8(ng2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            ng2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
            this.h.setInputMethodMode(2);
            this.h.getContentView().setFocusableInTouchMode(true);
            while (view != eVar.getFragmentView()) {
                if (view.getParent() == null) {
                    return;
                }
                f += view.getX();
                f2 += view.getY();
                view = (View) view.getParent();
            }
            if (z) {
                measuredWidth = f - an.O(8.0f);
                measuredHeight = an.O(16.0f);
            } else {
                measuredWidth = f - (ng2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ng2Var.getMeasuredHeight() / 2.0f;
            }
            this.h.showAtLocation(eVar.getFragmentView(), 0, (int) measuredWidth, (int) (f2 - measuredHeight));
            this.h.b();
        }
    }

    public final void e(long j, long j2, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.j < 200) {
            an.h3(new e60(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean t2 = kq7.w1(i4).t2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (t2) {
            c8Var.k(qo6.M0(2131743297, null), 2131232427, null);
            i = ord.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(qo6.M0(2131747940, null), 2131232271, null);
            int i5 = ord.k7;
            c8Var2.setVisibility(0);
            if (kq7.w1(i4).u2(j, j2)) {
                c8Var2.k(qo6.M0(2131744804, null), 2131232417, null);
            } else {
                c8Var2.k(qo6.M0(2131744802, null), 2131232418, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!t2 && !this.o) {
            SharedPreferences sharedPreferences = kq7.w1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        } else {
            i2 = 0;
            i3 = 0;
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(vwd.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(vwd.a(i2));
            c8Var4.setText(b(i2));
        } else {
            c8Var4.setVisibility(8);
        }
        c(c8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet != null && !hashSet.isEmpty()) {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(an.S2(qo6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), ord.h6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
