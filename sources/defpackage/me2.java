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
public final class me2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final ke2 f;
    public final int g;
    public o8 h;
    public final le2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public me2(Context context, int i, xq8 xq8Var, boolean z, final le2 le2Var, ewb ewbVar) {
        int i2;
        this.g = i;
        this.i = le2Var;
        if (z) {
            i2 = 2131232590;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, ewbVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.U = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (xq8Var != null) {
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, jh6.M0(2131753742, null), false, ewbVar);
            this.a = c;
            c.setOnClickListener(new f80(xq8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232413, jh6.M0(2131744925, null), false, ewbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final me2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                le2 le2Var2 = le2Var;
                me2 me2Var = this.b;
                switch (b) {
                    case 0:
                        me2Var.a();
                        le2Var2.q();
                        return;
                    case 1:
                        me2Var.a();
                        le2Var2.s(me2Var.l);
                        return;
                    case 2:
                        me2Var.a();
                        le2Var2.s(me2Var.k);
                        return;
                    case 3:
                        me2Var.a();
                        le2Var2.n();
                        return;
                    case 4:
                        me2Var.a();
                        am.f3(new je2(le2Var2, (byte) 0));
                        return;
                    default:
                        le2Var2.h();
                        me2Var.a();
                        return;
                }
            }
        });
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232267, jh6.M0(2131748038, null), false, ewbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final me2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                le2 le2Var2 = le2Var;
                me2 me2Var = this.b;
                switch (b) {
                    case 0:
                        me2Var.a();
                        le2Var2.q();
                        return;
                    case 1:
                        me2Var.a();
                        le2Var2.s(me2Var.l);
                        return;
                    case 2:
                        me2Var.a();
                        le2Var2.s(me2Var.k);
                        return;
                    case 3:
                        me2Var.a();
                        le2Var2.n();
                        return;
                    case 4:
                        me2Var.a();
                        am.f3(new je2(le2Var2, (byte) 0));
                        return;
                    default:
                        le2Var2.h();
                        me2Var.a();
                        return;
                }
            }
        });
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232267, jh6.M0(2131748038, null), false, ewbVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final me2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                le2 le2Var2 = le2Var;
                me2 me2Var = this.b;
                switch (b) {
                    case 0:
                        me2Var.a();
                        le2Var2.q();
                        return;
                    case 1:
                        me2Var.a();
                        le2Var2.s(me2Var.l);
                        return;
                    case 2:
                        me2Var.a();
                        le2Var2.s(me2Var.k);
                        return;
                    case 3:
                        me2Var.a();
                        le2Var2.n();
                        return;
                    case 4:
                        me2Var.a();
                        am.f3(new je2(le2Var2, (byte) 0));
                        return;
                    default:
                        le2Var2.h();
                        me2Var.a();
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232268, jh6.M0(2131748035, null), false, ewbVar).setOnClickListener(new ie2(this, context, ewbVar, i, le2Var, (byte) 0));
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232116, jh6.M0(2131747575, null), false, ewbVar).setOnClickListener(new View.OnClickListener(this) {
            public final me2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                le2 le2Var2 = le2Var;
                me2 me2Var = this.b;
                switch (b) {
                    case 0:
                        me2Var.a();
                        le2Var2.q();
                        return;
                    case 1:
                        me2Var.a();
                        le2Var2.s(me2Var.l);
                        return;
                    case 2:
                        me2Var.a();
                        le2Var2.s(me2Var.k);
                        return;
                    case 3:
                        me2Var.a();
                        le2Var2.n();
                        return;
                    case 4:
                        me2Var.a();
                        am.f3(new je2(le2Var2, (byte) 0));
                        return;
                    default:
                        le2Var2.h();
                        me2Var.a();
                        return;
                }
            }
        });
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, ewbVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final me2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                le2 le2Var2 = le2Var;
                me2 me2Var = this.b;
                switch (b) {
                    case 0:
                        me2Var.a();
                        le2Var2.q();
                        return;
                    case 1:
                        me2Var.a();
                        le2Var2.s(me2Var.l);
                        return;
                    case 2:
                        me2Var.a();
                        le2Var2.s(me2Var.k);
                        return;
                    case 3:
                        me2Var.a();
                        le2Var2.n();
                        return;
                    case 4:
                        me2Var.a();
                        am.f3(new je2(le2Var2, (byte) 0));
                        return;
                    default:
                        le2Var2.h();
                        me2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        hxb.h(jwb.H8, ewbVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, b1f.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(am.M(13.0f), am.M(8.0f), am.M(13.0f), am.M(8.0f));
        textView.setTextSize(1, 13.0f);
        hxb.X(textView, jwb.E8, ewbVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, b1f.o(-2, -2));
        int i3 = jwb.I5;
        pg0 Y = jwb.Y(jwb.w0(i3, ewbVar), 0, 6);
        dxb M = hxb.M(i3);
        textView.setBackground(Y);
        hxb.j(textView, Y, null, M, ewbVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final me2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                le2 le2Var2 = le2Var;
                me2 me2Var = this.b;
                switch (b) {
                    case 0:
                        me2Var.a();
                        le2Var2.q();
                        return;
                    case 1:
                        me2Var.a();
                        le2Var2.s(me2Var.l);
                        return;
                    case 2:
                        me2Var.a();
                        le2Var2.s(me2Var.k);
                        return;
                    case 3:
                        me2Var.a();
                        le2Var2.n();
                        return;
                    case 4:
                        me2Var.a();
                        am.f3(new je2(le2Var2, (byte) 0));
                        return;
                    default:
                        le2Var2.h();
                        me2Var.a();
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
            sb.append(jh6.M0(2131745348, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(jh6.M0(2131745347, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(jh6.M0(2131745346, null));
        }
        return jh6.a0("MuteForButton", null, 2131748036, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int x0 = jwb.x0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() != null && c8Var.getTextView().getCurrentTextColor() == x0) {
            return;
        }
        c8Var.d(x0, x0);
        c8Var.setSelectorColor(jwb.r1(0.1f, x0));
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
            ke2 ke2Var = this.f;
            o8 o8Var = new o8(ke2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            ke2Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - am.O(8.0f);
                measuredHeight = am.O(16.0f);
            } else {
                measuredWidth = f - (ke2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ke2Var.getMeasuredHeight() / 2.0f;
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
            am.f3(new v40(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = li7.s1(i4).p2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (p2) {
            c8Var.k(jh6.M0(2131743422, null), 2131232422, null);
            i = jwb.x6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(jh6.M0(2131748033, null), 2131232266, null);
            int i5 = jwb.q7;
            c8Var2.setVisibility(0);
            if (li7.s1(i4).q2(j, j2)) {
                c8Var2.k(jh6.M0(2131744927, null), 2131232412, null);
            } else {
                c8Var2.k(jh6.M0(2131744925, null), 2131232413, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!p2 && !this.o) {
            SharedPreferences sharedPreferences = li7.s1(i4).Z3;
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
            c8Var3.getImageView().setImageDrawable(a1c.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(a1c.a(i2));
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
            textView.setText(am.Q2(jh6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), jwb.n6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
