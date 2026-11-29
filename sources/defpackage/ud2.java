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
public final class ud2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final sd2 f;
    public final int g;
    public m8 h;
    public final td2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ud2(Context context, int i, rl8 rl8Var, boolean z, final td2 td2Var, wqb wqbVar) {
        int i2;
        this.g = i;
        this.i = td2Var;
        if (z) {
            i2 = 2131232581;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, wqbVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.U = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (rl8Var != null) {
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232063, nd6.M0(2131753717, null), false, wqbVar);
            this.a = c;
            c.setOnClickListener(new x70(rl8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232409, nd6.M0(2131744971, null), false, wqbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        return;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        return;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        return;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        return;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        return;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        return;
                }
            }
        });
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232263, nd6.M0(2131748033, null), false, wqbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        return;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        return;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        return;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        return;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        return;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        return;
                }
            }
        });
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232263, nd6.M0(2131748033, null), false, wqbVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        return;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        return;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        return;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        return;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        return;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232264, nd6.M0(2131748030, null), false, wqbVar).setOnClickListener(new qd2(this, context, wqbVar, i, td2Var, (byte) 0));
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232112, nd6.M0(2131747612, null), false, wqbVar).setOnClickListener(new View.OnClickListener(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        return;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        return;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        return;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        return;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        return;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        return;
                }
            }
        });
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, wqbVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        return;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        return;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        return;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        return;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        return;
                    default:
                        td2Var2.l();
                        ud2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        asb.h(brb.H8, wqbVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, dve.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(hm.L(13.0f), hm.L(8.0f), hm.L(13.0f), hm.L(8.0f));
        textView.setTextSize(1, 13.0f);
        asb.X(textView, brb.E8, wqbVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, dve.o(-2, -2));
        int i3 = brb.I5;
        hg0 Y = brb.Y(brb.v0(i3, wqbVar), 0, 6);
        wrb M = asb.M(i3);
        textView.setBackground(Y);
        asb.j(textView, Y, null, M, wqbVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ud2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                td2 td2Var2 = td2Var;
                ud2 ud2Var = this.b;
                switch (b) {
                    case 0:
                        ud2Var.a();
                        td2Var2.r();
                        return;
                    case 1:
                        ud2Var.a();
                        td2Var2.t(ud2Var.l);
                        return;
                    case 2:
                        ud2Var.a();
                        td2Var2.t(ud2Var.k);
                        return;
                    case 3:
                        ud2Var.a();
                        td2Var2.n();
                        return;
                    case 4:
                        ud2Var.a();
                        hm.c3(new rd2(td2Var2, (byte) 0));
                        return;
                    default:
                        td2Var2.l();
                        ud2Var.a();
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
            sb.append(nd6.M0(2131745388, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(nd6.M0(2131745387, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(nd6.M0(2131745386, null));
        }
        return nd6.a0("MuteForButton", null, 2131748031, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int w0 = brb.w0(null, i, false);
        a8Var.c(i, i);
        a8Var.h(0.1f, i);
        if (a8Var.getTextView() != null && a8Var.getTextView().getCurrentTextColor() == w0) {
            return;
        }
        a8Var.d(w0, w0);
        a8Var.setSelectorColor(brb.p1(0.1f, w0));
    }

    public final void a() {
        m8 m8Var = this.h;
        if (m8Var != null) {
            m8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            sd2 sd2Var = this.f;
            m8 m8Var = new m8(sd2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            sd2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - hm.N(8.0f);
                measuredHeight = hm.N(16.0f);
            } else {
                measuredWidth = f - (sd2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = sd2Var.getMeasuredHeight() / 2.0f;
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
            hm.c3(new n40(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean q2 = ye7.t1(i4).q2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (q2) {
            a8Var.j(nd6.M0(2131743471, null), 2131232418, null);
            i = brb.x6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.j(nd6.M0(2131748028, null), 2131232262, null);
            int i5 = brb.q7;
            a8Var2.setVisibility(0);
            if (ye7.t1(i4).r2(j, j2)) {
                a8Var2.j(nd6.M0(2131744973, null), 2131232408, null);
            } else {
                a8Var2.j(nd6.M0(2131744971, null), 2131232409, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!q2 && !this.o) {
            SharedPreferences sharedPreferences = ye7.t1(i4).X3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        } else {
            i2 = 0;
            i3 = 0;
        }
        a8 a8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            a8Var3.setVisibility(0);
            a8Var3.getImageView().setImageDrawable(tvb.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(tvb.a(i2));
            a8Var4.setText(b(i2));
        } else {
            a8Var4.setVisibility(8);
        }
        c(a8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet != null && !hashSet.isEmpty()) {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(hm.N2(nd6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), brb.n6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
