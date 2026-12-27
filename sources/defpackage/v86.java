package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v86 extends d01 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public t86 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ne2 n1;
    public r86 o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public TLRPC.Peer v1;
    public TLRPC.Peer w1;
    public TLRPC.InputPeer x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, t86 t86Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    t86Var.a(kq7.w1(i3).n1(vh7.F1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                } else {
                    B0(context, j, B1, eVar, i, peer, t86Var);
                    return;
                }
            }
            df dfVar = new df(3, null, context);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = kq7.w1(i3).n1(j);
            dfVar.setOnCancelListener(new o86(k5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new gd5(dfVar, k5Var, t86Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                dfVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, t86 t86Var) {
        int i2;
        q86 q86Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                z53 z53Var = new z53(eVar, arrayList, j, t86Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(z53Var);
                    return;
                } else {
                    z53Var.show();
                    return;
                }
            }
            return;
        }
        ?? d01Var = new d01(context, false);
        d01Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        d01Var.r1 = arrayList2;
        d01Var.A1 = t86Var;
        d01Var.u1 = i;
        Drawable e = w50.e(context, 2131232760);
        d01Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) d01Var.r1.get(i6);
                    if (vh7.F1(peer2) == selfId) {
                        d01Var.w1 = peer2;
                        d01Var.v1 = peer2;
                        break;
                    }
                    i6++;
                }
            } else if (peer != null) {
                long F1 = vh7.F1(peer);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) d01Var.r1.get(i7);
                    if (vh7.F1(peer3) == F1) {
                        d01Var.w1 = peer3;
                        d01Var.v1 = peer3;
                        break;
                    }
                    i7++;
                }
            } else {
                d01Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = d01Var.k1;
            i2 = ord.v0(null, ord.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = ord.v0(null, ord.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            d01Var.l1 = true;
            d01Var.m1 = v0;
            d01Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        d01Var.E(i2);
        if (d01Var.u1 == 0) {
            ?? p86Var = new p86(d01Var, context);
            p86Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(p86Var);
            d01Var.Q = nestedScrollView;
            q86Var = p86Var;
        } else {
            q86 q86Var2 = new q86(d01Var, context);
            d01Var.b = q86Var2;
            q86Var2.setWillNotDraw(false);
            ViewGroup viewGroup = d01Var.b;
            int i8 = d01Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            q86Var = q86Var2;
        }
        TLRPC.Chat O0 = kq7.w1(d01Var.a).O0(Long.valueOf(-j));
        r86 r86Var = new r86(d01Var, context);
        d01Var.o1 = r86Var;
        d01Var.getContext();
        if (d01Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        r86Var.setLayoutManager(new xh6(i3, false));
        r86Var.setAdapter(new u86(d01Var, context));
        r86Var.setVerticalScrollBarEnabled(false);
        r86Var.setClipToPadding(false);
        r86Var.setEnabled(true);
        r86Var.setSelectorDrawableColor(0);
        qsd.l(r86Var, 21, ord.u5, null);
        r86Var.setOnScrollListener(new s86(d01Var));
        r86Var.setOnItemClickListener(new k0(d01Var, O0, (byte) 14));
        if (i != 0) {
            q86Var.addView(r86Var, tzg.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            r86Var.setSelectorDrawableColor(0);
            r86Var.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624340, 120, 120, null);
            imageView.d();
            q86Var.addView(imageView, tzg.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        d01Var.p1 = textView;
        g19.w(textView, 1, 20.0f);
        if (i == 2) {
            qsd.X(textView, ord.Wg, null);
        } else {
            qsd.X(textView, ord.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (yg2.W(O0)) {
                textView.setText(qo6.M0(2131744356, null));
            } else {
                textView.setText(qo6.M0(2131744353, null));
            }
            q86Var.addView(textView, tzg.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(qo6.M0(2131742831, null));
            } else if (yg2.W(O0)) {
                textView.setText(qo6.M0(2131742921, null));
            } else {
                textView.setText(qo6.M0(2131742813, null));
            }
            q86Var.addView(textView, tzg.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(d01Var.getContext());
        d01Var.q1 = textView2;
        if (i == 2) {
            qsd.X(textView2, ord.Xg, null);
        } else {
            qsd.X(textView2, ord.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = d01Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long F12 = vh7.F1((TLRPC.Peer) d01Var.r1.get(i9));
            if (F12 < 0) {
                TLRPC.Chat O02 = kq7.w1(d01Var.a).O0(Long.valueOf(-F12));
                if (!yg2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        d01Var.q1.setMovementMethod(new wm((byte) 0));
        qsd.G(d01Var.q1, ord.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (yg2.T(O0) && !O0.megagroup) {
                sb.append(qo6.M0(2131742903, null));
            } else {
                sb.append(qo6.M0(2131742778, null));
            }
            if (d01Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(qo6.M0(2131742888, null));
            } else {
                d01Var.o1.setVisibility(8);
            }
            d01Var.q1.setText(sb);
            d01Var.q1.setGravity(49);
            q86Var.addView(d01Var.q1, tzg.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = d01Var.q1;
            if (z) {
                textView3.setText(qo6.M0(2131742776, null));
            } else {
                textView3.setText(qo6.M0(2131742777, null));
            }
            TextView textView4 = d01Var.q1;
            if (qo6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            q86Var.addView(d01Var.q1, tzg.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            r86 r86Var2 = d01Var.o1;
            if (d01Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            q86Var.addView(r86Var2, tzg.t(i5, 95, 49, 0, 6, 0, 0));
        }
        ne2 ne2Var = new ne2(d01Var, context, false);
        d01Var.n1 = ne2Var;
        ((View) ne2Var.d).setOnClickListener(new j46(d01Var, t86Var, (byte) 3));
        if (d01Var.u1 == 0) {
            q86Var.addView(ne2Var, tzg.t(-1, 50, 51, 0, 0, 0, 0));
            ne2 ne2Var2 = new ne2(d01Var, context, true);
            if (yg2.W(O0)) {
                ne2Var2.a(qo6.M0(2131742907, null), false);
            } else {
                ne2Var2.a(qo6.M0(2131742786, null), false);
            }
            ((View) ne2Var2.d).setOnClickListener(new t75(d01Var, (byte) 18));
            q86Var.addView(ne2Var2, tzg.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            q86Var.addView(ne2Var, tzg.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        d01Var.C0(O0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(d01Var);
                return;
            }
            return;
        }
        d01Var.show();
    }

    public static void z0(Activity activity, long j, k5 k5Var, rs7 rs7Var) {
        int i = E1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            rs7Var.p(z);
            return;
        }
        df dfVar = new df(3, null, activity);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(i2).n1(j);
        dfVar.setOnCancelListener(new o86(k5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wv0(dfVar, j, k5Var, rs7Var)), (byte) 1));
        try {
            dfVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            t86 t86Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            t86Var.a(inputPeer, z, this.y1, false);
        }
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        String str;
        ne2 ne2Var = this.n1;
        if (this.u1 == 0) {
            if (yg2.W(chat)) {
                ne2Var.a(qo6.a0("VoipChannelStartVoiceChat", null, 2131742900, new Object[0]), z);
                return;
            } else {
                ne2Var.a(qo6.a0("VoipGroupStartVoiceChat", null, 2131742769, new Object[0]), z);
                return;
            }
        }
        long F1 = vh7.F1(this.v1);
        boolean D = dm3.D(F1);
        int i = this.a;
        if (D) {
            ne2Var.a(qo6.a0("VoipGroupContinueAs", null, 2131742836, zfe.k(kq7.w1(i).b2(Long.valueOf(F1)), true)), z);
            return;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-F1));
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        ne2Var.a(qo6.a0("VoipGroupContinueAs", null, 2131742836, str), z);
    }

    public final void D0() {
        r86 r86Var = this.o1;
        if (this.u1 != 0) {
            if (r86Var.getChildCount() <= 0) {
                int paddingTop = r86Var.getPaddingTop();
                this.t1 = paddingTop;
                r86Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = r86Var.getChildAt(0);
            yn9 yn9Var = (yn9) r86Var.J(childAt);
            int top = childAt.getTop() - an.M(9.0f);
            if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(an.M(19.0f) + top);
                this.q1.setTranslationY(an.M(56.0f) + top);
                this.t1 = i;
                r86Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void m0() {
        Drawable drawable;
        super.m0();
        try {
            int v0 = ord.v0(null, ord.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
