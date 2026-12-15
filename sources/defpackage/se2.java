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
public final class se2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final qe2 f;
    public final int g;
    public o8 h;
    public final re2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public se2(Context context, int i, bs8 bs8Var, boolean z, final re2 re2Var, ayb aybVar) {
        int i2;
        this.g = i;
        this.i = re2Var;
        if (z) {
            i2 = 2131232590;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, aybVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.U = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (bs8Var != null) {
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, ii6.M0(2131753742, null), false, aybVar);
            this.a = c;
            c.setOnClickListener(new g80(bs8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232413, ii6.M0(2131744909, null), false, aybVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final se2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                re2 re2Var2 = re2Var;
                se2 se2Var = this.b;
                switch (b) {
                    case 0:
                        se2Var.a();
                        re2Var2.p();
                        return;
                    case 1:
                        se2Var.a();
                        re2Var2.t(se2Var.l);
                        return;
                    case 2:
                        se2Var.a();
                        re2Var2.t(se2Var.k);
                        return;
                    case 3:
                        se2Var.a();
                        re2Var2.l();
                        return;
                    case 4:
                        se2Var.a();
                        bm.f3(new pe2(re2Var2, (byte) 0));
                        return;
                    default:
                        re2Var2.j();
                        se2Var.a();
                        return;
                }
            }
        });
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232267, ii6.M0(2131748022, null), false, aybVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final se2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                re2 re2Var2 = re2Var;
                se2 se2Var = this.b;
                switch (b) {
                    case 0:
                        se2Var.a();
                        re2Var2.p();
                        return;
                    case 1:
                        se2Var.a();
                        re2Var2.t(se2Var.l);
                        return;
                    case 2:
                        se2Var.a();
                        re2Var2.t(se2Var.k);
                        return;
                    case 3:
                        se2Var.a();
                        re2Var2.l();
                        return;
                    case 4:
                        se2Var.a();
                        bm.f3(new pe2(re2Var2, (byte) 0));
                        return;
                    default:
                        re2Var2.j();
                        se2Var.a();
                        return;
                }
            }
        });
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232267, ii6.M0(2131748022, null), false, aybVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final se2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                re2 re2Var2 = re2Var;
                se2 se2Var = this.b;
                switch (b) {
                    case 0:
                        se2Var.a();
                        re2Var2.p();
                        return;
                    case 1:
                        se2Var.a();
                        re2Var2.t(se2Var.l);
                        return;
                    case 2:
                        se2Var.a();
                        re2Var2.t(se2Var.k);
                        return;
                    case 3:
                        se2Var.a();
                        re2Var2.l();
                        return;
                    case 4:
                        se2Var.a();
                        bm.f3(new pe2(re2Var2, (byte) 0));
                        return;
                    default:
                        re2Var2.j();
                        se2Var.a();
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232268, ii6.M0(2131748019, null), false, aybVar).setOnClickListener(new oe2(this, context, aybVar, i, re2Var, (byte) 0));
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, ii6.M0(2131747559, null), false, aybVar).setOnClickListener(new View.OnClickListener(this) {
            public final se2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                re2 re2Var2 = re2Var;
                se2 se2Var = this.b;
                switch (b) {
                    case 0:
                        se2Var.a();
                        re2Var2.p();
                        return;
                    case 1:
                        se2Var.a();
                        re2Var2.t(se2Var.l);
                        return;
                    case 2:
                        se2Var.a();
                        re2Var2.t(se2Var.k);
                        return;
                    case 3:
                        se2Var.a();
                        re2Var2.l();
                        return;
                    case 4:
                        se2Var.a();
                        bm.f3(new pe2(re2Var2, (byte) 0));
                        return;
                    default:
                        re2Var2.j();
                        se2Var.a();
                        return;
                }
            }
        });
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, aybVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final se2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                re2 re2Var2 = re2Var;
                se2 se2Var = this.b;
                switch (b) {
                    case 0:
                        se2Var.a();
                        re2Var2.p();
                        return;
                    case 1:
                        se2Var.a();
                        re2Var2.t(se2Var.l);
                        return;
                    case 2:
                        se2Var.a();
                        re2Var2.t(se2Var.k);
                        return;
                    case 3:
                        se2Var.a();
                        re2Var2.l();
                        return;
                    case 4:
                        se2Var.a();
                        bm.f3(new pe2(re2Var2, (byte) 0));
                        return;
                    default:
                        re2Var2.j();
                        se2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        gzb.h(eyb.B8, aybVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, j3f.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        gzb.X(textView, eyb.y8, aybVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, j3f.o(-2, -2));
        int i3 = eyb.C5;
        xv9 V = eyb.V(eyb.u0(i3, aybVar), 0, 6);
        czb M = gzb.M(i3);
        textView.setBackground(V);
        gzb.j(textView, V, null, M, aybVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final se2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                re2 re2Var2 = re2Var;
                se2 se2Var = this.b;
                switch (b) {
                    case 0:
                        se2Var.a();
                        re2Var2.p();
                        return;
                    case 1:
                        se2Var.a();
                        re2Var2.t(se2Var.l);
                        return;
                    case 2:
                        se2Var.a();
                        re2Var2.t(se2Var.k);
                        return;
                    case 3:
                        se2Var.a();
                        re2Var2.l();
                        return;
                    case 4:
                        se2Var.a();
                        bm.f3(new pe2(re2Var2, (byte) 0));
                        return;
                    default:
                        re2Var2.j();
                        se2Var.a();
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
            sb.append(ii6.M0(2131745332, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(ii6.M0(2131745331, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(ii6.M0(2131745330, null));
        }
        return ii6.a0("MuteForButton", null, 2131748020, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = eyb.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() != null && c8Var.getTextView().getCurrentTextColor() == v0) {
            return;
        }
        c8Var.d(v0, v0);
        c8Var.setSelectorColor(eyb.p1(0.1f, v0));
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
            qe2 qe2Var = this.f;
            o8 o8Var = new o8(qe2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            qe2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - bm.O(8.0f);
                measuredHeight = bm.O(16.0f);
            } else {
                measuredWidth = f - (qe2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = qe2Var.getMeasuredHeight() / 2.0f;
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
            bm.f3(new w40(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = mj7.s1(i4).p2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (p2) {
            c8Var.k(ii6.M0(2131743406, null), 2131232422, null);
            i = eyb.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(ii6.M0(2131748017, null), 2131232266, null);
            int i5 = eyb.k7;
            c8Var2.setVisibility(0);
            if (mj7.s1(i4).q2(j, j2)) {
                c8Var2.k(ii6.M0(2131744911, null), 2131232412, null);
            } else {
                c8Var2.k(ii6.M0(2131744909, null), 2131232413, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!p2 && !this.o) {
            SharedPreferences sharedPreferences = mj7.s1(i4).Z3;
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
            c8Var3.getImageView().setImageDrawable(b3c.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(b3c.a(i2));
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
            textView.setText(bm.Q2(ii6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), eyb.h6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
