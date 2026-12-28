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
public final class he2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final fe2 f;
    public final int g;
    public m8 h;
    public final ge2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public he2(Context context, int i, tr8 tr8Var, boolean z, final ge2 ge2Var, wie wieVar) {
        int i2;
        this.g = i;
        this.i = ge2Var;
        if (z) {
            i2 = 2131232595;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, wieVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a0 = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (tr8Var != null) {
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, ki6.M0(2131753710, null), false, wieVar);
            this.a = c;
            c.setOnClickListener(new z80(tr8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232418, ki6.M0(2131744802, null), false, wieVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ge2 ge2Var2 = ge2Var;
                he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        he2Var.a();
                        ge2Var2.w();
                        return;
                    case 1:
                        he2Var.a();
                        ge2Var2.z(he2Var.l);
                        return;
                    case 2:
                        he2Var.a();
                        ge2Var2.z(he2Var.k);
                        return;
                    case 3:
                        he2Var.a();
                        ge2Var2.r();
                        return;
                    case 4:
                        he2Var.a();
                        nm.h3(new va2(ge2Var2, (byte) 2));
                        return;
                    default:
                        ge2Var2.n();
                        he2Var.a();
                        return;
                }
            }
        });
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, ki6.M0(2131747945, null), false, wieVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ge2 ge2Var2 = ge2Var;
                he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        he2Var.a();
                        ge2Var2.w();
                        return;
                    case 1:
                        he2Var.a();
                        ge2Var2.z(he2Var.l);
                        return;
                    case 2:
                        he2Var.a();
                        ge2Var2.z(he2Var.k);
                        return;
                    case 3:
                        he2Var.a();
                        ge2Var2.r();
                        return;
                    case 4:
                        he2Var.a();
                        nm.h3(new va2(ge2Var2, (byte) 2));
                        return;
                    default:
                        ge2Var2.n();
                        he2Var.a();
                        return;
                }
            }
        });
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, ki6.M0(2131747945, null), false, wieVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ge2 ge2Var2 = ge2Var;
                he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        he2Var.a();
                        ge2Var2.w();
                        return;
                    case 1:
                        he2Var.a();
                        ge2Var2.z(he2Var.l);
                        return;
                    case 2:
                        he2Var.a();
                        ge2Var2.z(he2Var.k);
                        return;
                    case 3:
                        he2Var.a();
                        ge2Var2.r();
                        return;
                    case 4:
                        he2Var.a();
                        nm.h3(new va2(ge2Var2, (byte) 2));
                        return;
                    default:
                        ge2Var2.n();
                        he2Var.a();
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232273, ki6.M0(2131747942, null), false, wieVar).setOnClickListener(new ee2(this, context, wieVar, i, ge2Var, (byte) 0));
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, ki6.M0(2131747482, null), false, wieVar).setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ge2 ge2Var2 = ge2Var;
                he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        he2Var.a();
                        ge2Var2.w();
                        return;
                    case 1:
                        he2Var.a();
                        ge2Var2.z(he2Var.l);
                        return;
                    case 2:
                        he2Var.a();
                        ge2Var2.z(he2Var.k);
                        return;
                    case 3:
                        he2Var.a();
                        ge2Var2.r();
                        return;
                    case 4:
                        he2Var.a();
                        nm.h3(new va2(ge2Var2, (byte) 2));
                        return;
                    default:
                        ge2Var2.n();
                        he2Var.a();
                        return;
                }
            }
        });
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, wieVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ge2 ge2Var2 = ge2Var;
                he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        he2Var.a();
                        ge2Var2.w();
                        return;
                    case 1:
                        he2Var.a();
                        ge2Var2.z(he2Var.l);
                        return;
                    case 2:
                        he2Var.a();
                        ge2Var2.z(he2Var.k);
                        return;
                    case 3:
                        he2Var.a();
                        ge2Var2.r();
                        return;
                    case 4:
                        he2Var.a();
                        nm.h3(new va2(ge2Var2, (byte) 2));
                        return;
                    default:
                        ge2Var2.n();
                        he2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        cke.h(aje.B8, wieVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, nqh.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        cke.X(textView, aje.y8, wieVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, nqh.o(-2, -2));
        int i3 = aje.C5;
        wu9 W = aje.W(aje.u0(i3, wieVar), 0, 6);
        yje M = cke.M(i3);
        textView.setBackground(W);
        cke.j(textView, W, null, M, wieVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ge2 ge2Var2 = ge2Var;
                he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        he2Var.a();
                        ge2Var2.w();
                        return;
                    case 1:
                        he2Var.a();
                        ge2Var2.z(he2Var.l);
                        return;
                    case 2:
                        he2Var.a();
                        ge2Var2.z(he2Var.k);
                        return;
                    case 3:
                        he2Var.a();
                        ge2Var2.r();
                        return;
                    case 4:
                        he2Var.a();
                        nm.h3(new va2(ge2Var2, (byte) 2));
                        return;
                    default:
                        ge2Var2.n();
                        he2Var.a();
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
            sb.append(ki6.M0(2131745254, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(ki6.M0(2131745253, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(ki6.M0(2131745252, null));
        }
        return ki6.a0("MuteForButton", null, 2131747943, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int v0 = aje.v0(null, i, false);
        a8Var.c(i, i);
        a8Var.i(0.1f, i);
        if (a8Var.getTextView() != null && a8Var.getTextView().getCurrentTextColor() == v0) {
            return;
        }
        a8Var.d(v0, v0);
        a8Var.setSelectorColor(aje.q1(0.1f, v0));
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
            fe2 fe2Var = this.f;
            m8 m8Var = new m8(fe2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            fe2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - nm.O(8.0f);
                measuredHeight = nm.O(16.0f);
            } else {
                measuredWidth = f - (fe2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = fe2Var.getMeasuredHeight() / 2.0f;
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
            nm.h3(new p50(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean t2 = gj7.w1(i4).t2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (t2) {
            a8Var.k(ki6.M0(2131743297, null), 2131232427, null);
            i = aje.r6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.k(ki6.M0(2131747940, null), 2131232271, null);
            int i5 = aje.k7;
            a8Var2.setVisibility(0);
            if (gj7.w1(i4).u2(j, j2)) {
                a8Var2.k(ki6.M0(2131744804, null), 2131232417, null);
            } else {
                a8Var2.k(ki6.M0(2131744802, null), 2131232418, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!t2 && !this.o) {
            SharedPreferences sharedPreferences = gj7.w1(i4).c4;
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
            a8Var3.getImageView().setImageDrawable(xne.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(xne.a(i2));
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
            textView.setText(nm.S2(ki6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), aje.h6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
