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
public final class ie2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final ge2 f;
    public final int g;
    public m8 h;
    public final he2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ie2(Context context, int i, lt8 lt8Var, boolean z, final he2 he2Var, ule uleVar) {
        int i2;
        this.g = i;
        this.i = he2Var;
        if (z) {
            i2 = 2131232595;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, uleVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a0 = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (lt8Var != null) {
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, fj6.M0(2131753710, null), false, uleVar);
            this.a = c;
            c.setOnClickListener(new z80(lt8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232418, fj6.M0(2131744769, null), false, uleVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final ie2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        return;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        return;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        return;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        return;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        return;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        return;
                }
            }
        });
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, fj6.M0(2131747912, null), false, uleVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final ie2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        return;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        return;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        return;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        return;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        return;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        return;
                }
            }
        });
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, fj6.M0(2131747912, null), false, uleVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final ie2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        return;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        return;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        return;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        return;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        return;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232273, fj6.M0(2131747909, null), false, uleVar).setOnClickListener(new fe2(this, context, uleVar, i, he2Var, (byte) 0));
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, fj6.M0(2131747449, null), false, uleVar).setOnClickListener(new View.OnClickListener(this) {
            public final ie2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        return;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        return;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        return;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        return;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        return;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        return;
                }
            }
        });
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, uleVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final ie2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        return;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        return;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        return;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        return;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        return;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        ane.h(yle.B8, uleVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, euh.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        ane.X(textView, yle.y8, uleVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, euh.o(-2, -2));
        int i3 = yle.C5;
        qw9 W = yle.W(yle.u0(i3, uleVar), 0, 6);
        wme M = ane.M(i3);
        textView.setBackground(W);
        ane.j(textView, W, null, M, uleVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ie2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        return;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        return;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        return;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        return;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        return;
                    default:
                        he2Var2.n();
                        ie2Var.a();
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
            sb.append(fj6.M0(2131745221, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(fj6.M0(2131745220, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(fj6.M0(2131745219, null));
        }
        return fj6.a0("MuteForButton", null, 2131747910, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int v0 = yle.v0(null, i, false);
        a8Var.c(i, i);
        a8Var.i(0.1f, i);
        if (a8Var.getTextView() != null && a8Var.getTextView().getCurrentTextColor() == v0) {
            return;
        }
        a8Var.d(v0, v0);
        a8Var.setSelectorColor(yle.q1(0.1f, v0));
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
            ge2 ge2Var = this.f;
            m8 m8Var = new m8(ge2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            ge2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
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
                measuredWidth = f - (ge2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ge2Var.getMeasuredHeight() / 2.0f;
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
        boolean t2 = mk7.w1(i4).t2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (t2) {
            a8Var.k(fj6.M0(2131743263, null), 2131232427, null);
            i = yle.r6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.k(fj6.M0(2131747907, null), 2131232271, null);
            int i5 = yle.k7;
            a8Var2.setVisibility(0);
            if (mk7.w1(i4).u2(j, j2)) {
                a8Var2.k(fj6.M0(2131744771, null), 2131232417, null);
            } else {
                a8Var2.k(fj6.M0(2131744769, null), 2131232418, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!t2 && !this.o) {
            SharedPreferences sharedPreferences = mk7.w1(i4).c4;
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
            a8Var3.getImageView().setImageDrawable(yqe.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(yqe.a(i2));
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
            textView.setText(nm.S2(fj6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), yle.h6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
