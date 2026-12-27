package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class gqa extends o8 {
    public ArrayList A;
    public boolean B;
    public dqa C;
    public tja D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public aqa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public af6 u;
    public View v;
    public oo9 w;
    public xh6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        dqa dqaVar = this.C;
        if (dqaVar != null && dqaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new ah8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, rx1 rx1Var, dg dgVar, View view, int i) {
        TLRPC.User b2;
        s8c s8cVar = (s8c) list.get(i);
        if (!this.z) {
            if (s8cVar.premium_required && !mfe.h(mfe.w0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new dqa(this, context);
                }
                tja tjaVar = this.D;
                if (tjaVar != null) {
                    an.r(tjaVar);
                }
                if (this.C.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    an.x3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (rx1Var != null) {
                    dqa dqaVar = this.C;
                    px1 px1Var = rx1Var.Na;
                    tja tjaVar2 = new tja(this, rx1Var, (byte) 7);
                    ?? c51Var = new c51(context, px1Var);
                    Drawable drawable = context.getDrawable(2131232325);
                    vg0 vg0Var = c51Var.a;
                    vg0Var.setImageDrawable(drawable);
                    int themedColor = c51Var.getThemedColor(ord.qj);
                    c51Var.c = themedColor;
                    vg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    c51Var.b.setText(an.X2(qo6.M0(2131745211, null)));
                    o51 o51Var = new o51(px1Var, context, true);
                    o51Var.e(qo6.M0(2131745210, null));
                    o51Var.b = tjaVar2;
                    c51Var.setButton(o51Var);
                    q51 f = q51.f(dqaVar, c51Var, 1500);
                    f.e.addCallback(new eqa(this, f));
                    f.j();
                }
                tja tjaVar3 = new tja(this, windowManager, (byte) 8);
                this.D = tjaVar3;
                an.i3(tjaVar3, 2500L);
                return;
            }
            this.z = true;
            oo9 oo9Var = this.w;
            fqa fqaVar = (fqa) view;
            TLRPC.Peer peer = s8cVar.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) dgVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) dgVar.c;
            kq7 kq7Var = (kq7) dgVar.d;
            float f2 = ChatActivityEnterView.s9;
            if (chatActivityEnterView.u0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.O2(true);
            t12 t12Var = chatActivityEnterView.R3;
            if (t12Var == null || !t12Var.x0(dm3.n(peer))) {
                long j = chatActivityEnterView.I3;
                long n = dm3.n(peer);
                TLRPC.ChatFull P0 = kq7Var.P0(-j);
                if (P0 != null) {
                    P0.default_send_as = kq7Var.C1(n);
                    kq7Var.getMessagesStorage().T1(P0, false);
                    kq7Var.getNotificationCenter().k(e38.F, Long.valueOf(j), P0.default_send_as);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7Var.n1(j);
                tLMethod.send_as = kq7Var.n1(n);
                kq7Var.getConnectionsManager().sendRequest(tLMethod, new el7(kq7Var, j, (byte) 15), 64);
            }
            int[] iArr = new int[2];
            y4b y4bVar = fqaVar.a;
            boolean isSelected = y4bVar.isSelected();
            y4bVar.getLocationInWindow(iArr);
            y4bVar.a(true, true);
            y4b y4bVar2 = new y4b(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(j2));
                if (O0 != null) {
                    y4bVar2.setAvatar(O0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (b2 = kq7Var.b2(Long.valueOf(j4))) != null) {
                    y4bVar2.setAvatar(b2);
                }
            }
            for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
                View childAt = oo9Var.getChildAt(i2);
                if ((childAt instanceof fqa) && childAt != fqaVar) {
                    ((fqa) childAt).a.a(false, true);
                }
            }
            xq1 xq1Var = new xq1(chatActivityEnterView, y4bVar2, iArr, fqaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            an.i3(xq1Var, j3);
        }
    }

    public final void l(z8b... z8bVarArr) {
        aqa aqaVar = this.p;
        af6 af6Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((z8b) obj).d();
        }
        arrayList.clear();
        af6Var.setPivotX(an.M(8.0f));
        af6Var.setPivotY(af6Var.getMeasuredHeight() - an.M(8.0f));
        aqaVar.setPivotX(0.0f);
        aqaVar.setPivotY(0.0f);
        af6Var.setScaleX(1.0f);
        af6Var.setScaleY(1.0f);
        aqaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        z8b z8bVar = new z8b(af6Var, z8b.q);
        z8bVar.m = xr1.k(0.25f, 750.0f, 1.0f);
        z8bVar.b(new gz3(this) {
            public final gqa b;

            {
                this.b = this;
            }

            @Override
            public final void a(z8b z8bVar2, float f, float f2) {
                byte b = r2;
                gqa gqaVar = this.b;
                switch (b) {
                    case 0:
                        gqaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        gqaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        z8b z8bVar2 = new z8b(af6Var, z8b.r);
        z8bVar2.m = xr1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        z8bVar2.b(new gz3(this) {
            public final gqa b;

            {
                this.b = this;
            }

            @Override
            public final void a(z8b z8bVar22, float f, float f2) {
                byte b = r2;
                gqa gqaVar = this.b;
                switch (b) {
                    case 0:
                        gqaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        gqaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        ez3 ez3Var = z8b.v;
        z8b z8bVar3 = new z8b(af6Var, ez3Var);
        z8bVar3.m = xr1.k(0.0f, 750.0f, 1.0f);
        z8b z8bVar4 = new z8b(aqaVar, ez3Var);
        z8bVar4.m = xr1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(z8bVar, z8bVar2, z8bVar3, z8bVar4));
        for (z8b z8bVar5 : z8bVarArr) {
            if (z8bVar5 != null) {
                arrayList3.add(z8bVar5);
            }
        }
        if (z8bVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((z8b) arrayList3.get(0)).a(new yy0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            z8b z8bVar6 = (z8b) obj2;
            arrayList.add(z8bVar6);
            z8bVar6.a(new s41(this, z8bVar6, (byte) 5));
            z8bVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
