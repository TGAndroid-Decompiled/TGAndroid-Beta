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
public final class rd2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final pd2 f;
    public final int g;
    public m8 h;
    public final qd2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public rd2(Context context, int i, xn8 xn8Var, boolean z, final qd2 qd2Var, atb atbVar) {
        int i2;
        this.g = i;
        this.i = qd2Var;
        if (z) {
            i2 = 2131232584;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, atbVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.U = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (xn8Var != null) {
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, ue6.M0(2131753741, null), false, atbVar);
            this.a = c;
            c.setOnClickListener(new h70(xn8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232411, ue6.M0(2131744990, null), false, atbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final rd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qd2 qd2Var2 = qd2Var;
                rd2 rd2Var = this.b;
                switch (b) {
                    case 0:
                        rd2Var.a();
                        qd2Var2.r();
                        return;
                    case 1:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.l);
                        return;
                    case 2:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.k);
                        return;
                    case 3:
                        rd2Var.a();
                        qd2Var2.o();
                        return;
                    case 4:
                        rd2Var.a();
                        gl.d3(new od2(qd2Var2, (byte) 0));
                        return;
                    default:
                        qd2Var2.h();
                        rd2Var.a();
                        return;
                }
            }
        });
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232265, ue6.M0(2131748054, null), false, atbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final rd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qd2 qd2Var2 = qd2Var;
                rd2 rd2Var = this.b;
                switch (b) {
                    case 0:
                        rd2Var.a();
                        qd2Var2.r();
                        return;
                    case 1:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.l);
                        return;
                    case 2:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.k);
                        return;
                    case 3:
                        rd2Var.a();
                        qd2Var2.o();
                        return;
                    case 4:
                        rd2Var.a();
                        gl.d3(new od2(qd2Var2, (byte) 0));
                        return;
                    default:
                        qd2Var2.h();
                        rd2Var.a();
                        return;
                }
            }
        });
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232265, ue6.M0(2131748054, null), false, atbVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final rd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qd2 qd2Var2 = qd2Var;
                rd2 rd2Var = this.b;
                switch (b) {
                    case 0:
                        rd2Var.a();
                        qd2Var2.r();
                        return;
                    case 1:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.l);
                        return;
                    case 2:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.k);
                        return;
                    case 3:
                        rd2Var.a();
                        qd2Var2.o();
                        return;
                    case 4:
                        rd2Var.a();
                        gl.d3(new od2(qd2Var2, (byte) 0));
                        return;
                    default:
                        qd2Var2.h();
                        rd2Var.a();
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232266, ue6.M0(2131748051, null), false, atbVar).setOnClickListener(new nd2(this, context, atbVar, i, qd2Var, (byte) 0));
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, ue6.M0(2131747631, null), false, atbVar).setOnClickListener(new View.OnClickListener(this) {
            public final rd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qd2 qd2Var2 = qd2Var;
                rd2 rd2Var = this.b;
                switch (b) {
                    case 0:
                        rd2Var.a();
                        qd2Var2.r();
                        return;
                    case 1:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.l);
                        return;
                    case 2:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.k);
                        return;
                    case 3:
                        rd2Var.a();
                        qd2Var2.o();
                        return;
                    case 4:
                        rd2Var.a();
                        gl.d3(new od2(qd2Var2, (byte) 0));
                        return;
                    default:
                        qd2Var2.h();
                        rd2Var.a();
                        return;
                }
            }
        });
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, atbVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final rd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qd2 qd2Var2 = qd2Var;
                rd2 rd2Var = this.b;
                switch (b) {
                    case 0:
                        rd2Var.a();
                        qd2Var2.r();
                        return;
                    case 1:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.l);
                        return;
                    case 2:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.k);
                        return;
                    case 3:
                        rd2Var.a();
                        qd2Var2.o();
                        return;
                    case 4:
                        rd2Var.a();
                        gl.d3(new od2(qd2Var2, (byte) 0));
                        return;
                    default:
                        qd2Var2.h();
                        rd2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        cub.h(etb.H8, atbVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, vxe.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setTextSize(1, 13.0f);
        cub.X(textView, etb.E8, atbVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, vxe.o(-2, -2));
        int i3 = etb.I5;
        rf0 Y = etb.Y(etb.v0(i3, atbVar), 0, 6);
        ytb M = cub.M(i3);
        textView.setBackground(Y);
        cub.j(textView, Y, null, M, atbVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final rd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                qd2 qd2Var2 = qd2Var;
                rd2 rd2Var = this.b;
                switch (b) {
                    case 0:
                        rd2Var.a();
                        qd2Var2.r();
                        return;
                    case 1:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.l);
                        return;
                    case 2:
                        rd2Var.a();
                        qd2Var2.s(rd2Var.k);
                        return;
                    case 3:
                        rd2Var.a();
                        qd2Var2.o();
                        return;
                    case 4:
                        rd2Var.a();
                        gl.d3(new od2(qd2Var2, (byte) 0));
                        return;
                    default:
                        qd2Var2.h();
                        rd2Var.a();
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
            sb.append(ue6.M0(2131745407, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(ue6.M0(2131745406, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(ue6.M0(2131745405, null));
        }
        return ue6.a0("MuteForButton", null, 2131748052, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int w0 = etb.w0(null, i, false);
        a8Var.c(i, i);
        a8Var.h(0.1f, i);
        if (a8Var.getTextView() != null && a8Var.getTextView().getCurrentTextColor() == w0) {
            return;
        }
        a8Var.d(w0, w0);
        a8Var.setSelectorColor(etb.p1(0.1f, w0));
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
            pd2 pd2Var = this.f;
            m8 m8Var = new m8(pd2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            pd2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - gl.O(8.0f);
                measuredHeight = gl.O(16.0f);
            } else {
                measuredWidth = f - (pd2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = pd2Var.getMeasuredHeight() / 2.0f;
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
            gl.d3(new x30(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = fg7.s1(i4).p2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (p2) {
            a8Var.j(ue6.M0(2131743490, null), 2131232420, null);
            i = etb.x6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.j(ue6.M0(2131748049, null), 2131232264, null);
            int i5 = etb.q7;
            a8Var2.setVisibility(0);
            if (fg7.s1(i4).q2(j, j2)) {
                a8Var2.j(ue6.M0(2131744992, null), 2131232410, null);
            } else {
                a8Var2.j(ue6.M0(2131744990, null), 2131232411, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!p2 && !this.o) {
            SharedPreferences sharedPreferences = fg7.s1(i4).X3;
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
            a8Var3.getImageView().setImageDrawable(wxb.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(wxb.a(i2));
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
            textView.setText(gl.O2(ue6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), etb.n6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
