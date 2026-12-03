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
public final class fe2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final de2 f;
    public final int g;
    public m8 h;
    public final ee2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public fe2(Context context, int i, mo8 mo8Var, boolean z, final ee2 ee2Var, stb stbVar) {
        int i2;
        this.g = i;
        this.i = ee2Var;
        if (z) {
            i2 = 2131232584;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, stbVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.U = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (mo8Var != null) {
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, qf6.M0(2131753741, null), false, stbVar);
            this.a = c;
            c.setOnClickListener(new v70(mo8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232411, qf6.M0(2131744987, null), false, stbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final fe2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ee2 ee2Var2 = ee2Var;
                fe2 fe2Var = this.b;
                switch (b) {
                    case 0:
                        fe2Var.a();
                        ee2Var2.q();
                        return;
                    case 1:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.l);
                        return;
                    case 2:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.k);
                        return;
                    case 3:
                        fe2Var.a();
                        ee2Var2.p();
                        return;
                    case 4:
                        fe2Var.a();
                        pl.e3(new ce2(ee2Var2, (byte) 0));
                        return;
                    default:
                        ee2Var2.i();
                        fe2Var.a();
                        return;
                }
            }
        });
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232265, qf6.M0(2131748054, null), false, stbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final fe2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ee2 ee2Var2 = ee2Var;
                fe2 fe2Var = this.b;
                switch (b) {
                    case 0:
                        fe2Var.a();
                        ee2Var2.q();
                        return;
                    case 1:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.l);
                        return;
                    case 2:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.k);
                        return;
                    case 3:
                        fe2Var.a();
                        ee2Var2.p();
                        return;
                    case 4:
                        fe2Var.a();
                        pl.e3(new ce2(ee2Var2, (byte) 0));
                        return;
                    default:
                        ee2Var2.i();
                        fe2Var.a();
                        return;
                }
            }
        });
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232265, qf6.M0(2131748054, null), false, stbVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final fe2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ee2 ee2Var2 = ee2Var;
                fe2 fe2Var = this.b;
                switch (b) {
                    case 0:
                        fe2Var.a();
                        ee2Var2.q();
                        return;
                    case 1:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.l);
                        return;
                    case 2:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.k);
                        return;
                    case 3:
                        fe2Var.a();
                        ee2Var2.p();
                        return;
                    case 4:
                        fe2Var.a();
                        pl.e3(new ce2(ee2Var2, (byte) 0));
                        return;
                    default:
                        ee2Var2.i();
                        fe2Var.a();
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232266, qf6.M0(2131748051, null), false, stbVar).setOnClickListener(new be2(this, context, stbVar, i, ee2Var, (byte) 0));
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232114, qf6.M0(2131747631, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) {
            public final fe2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ee2 ee2Var2 = ee2Var;
                fe2 fe2Var = this.b;
                switch (b) {
                    case 0:
                        fe2Var.a();
                        ee2Var2.q();
                        return;
                    case 1:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.l);
                        return;
                    case 2:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.k);
                        return;
                    case 3:
                        fe2Var.a();
                        ee2Var2.p();
                        return;
                    case 4:
                        fe2Var.a();
                        pl.e3(new ce2(ee2Var2, (byte) 0));
                        return;
                    default:
                        ee2Var2.i();
                        fe2Var.a();
                        return;
                }
            }
        });
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, stbVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final fe2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ee2 ee2Var2 = ee2Var;
                fe2 fe2Var = this.b;
                switch (b) {
                    case 0:
                        fe2Var.a();
                        ee2Var2.q();
                        return;
                    case 1:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.l);
                        return;
                    case 2:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.k);
                        return;
                    case 3:
                        fe2Var.a();
                        ee2Var2.p();
                        return;
                    case 4:
                        fe2Var.a();
                        pl.e3(new ce2(ee2Var2, (byte) 0));
                        return;
                    default:
                        ee2Var2.i();
                        fe2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        uub.h(wtb.H8, stbVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, sye.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.E8, stbVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, sye.o(-2, -2));
        int i3 = wtb.I5;
        fg0 Y = wtb.Y(wtb.v0(i3, stbVar), 0, 6);
        qub M = uub.M(i3);
        textView.setBackground(Y);
        uub.j(textView, Y, null, M, stbVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final fe2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ee2 ee2Var2 = ee2Var;
                fe2 fe2Var = this.b;
                switch (b) {
                    case 0:
                        fe2Var.a();
                        ee2Var2.q();
                        return;
                    case 1:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.l);
                        return;
                    case 2:
                        fe2Var.a();
                        ee2Var2.s(fe2Var.k);
                        return;
                    case 3:
                        fe2Var.a();
                        ee2Var2.p();
                        return;
                    case 4:
                        fe2Var.a();
                        pl.e3(new ce2(ee2Var2, (byte) 0));
                        return;
                    default:
                        ee2Var2.i();
                        fe2Var.a();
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
            sb.append(qf6.M0(2131745404, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(qf6.M0(2131745403, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(qf6.M0(2131745402, null));
        }
        return qf6.a0("MuteForButton", null, 2131748052, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int w0 = wtb.w0(null, i, false);
        a8Var.c(i, i);
        a8Var.h(0.1f, i);
        if (a8Var.getTextView() != null && a8Var.getTextView().getCurrentTextColor() == w0) {
            return;
        }
        a8Var.d(w0, w0);
        a8Var.setSelectorColor(wtb.p1(0.1f, w0));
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
            de2 de2Var = this.f;
            m8 m8Var = new m8(de2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            de2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - pl.O(8.0f);
                measuredHeight = pl.O(16.0f);
            } else {
                measuredWidth = f - (de2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = de2Var.getMeasuredHeight() / 2.0f;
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
            pl.e3(new l40(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = ah7.s1(i4).p2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (p2) {
            a8Var.j(qf6.M0(2131743486, null), 2131232420, null);
            i = wtb.x6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.j(qf6.M0(2131748049, null), 2131232264, null);
            int i5 = wtb.q7;
            a8Var2.setVisibility(0);
            if (ah7.s1(i4).q2(j, j2)) {
                a8Var2.j(qf6.M0(2131744989, null), 2131232410, null);
            } else {
                a8Var2.j(qf6.M0(2131744987, null), 2131232411, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!p2 && !this.o) {
            SharedPreferences sharedPreferences = ah7.s1(i4).Z3;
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
            a8Var3.getImageView().setImageDrawable(oyb.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(oyb.a(i2));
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
            textView.setText(pl.P2(qf6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), wtb.n6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
