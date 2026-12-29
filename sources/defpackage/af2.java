package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class af2 extends e implements ax7 {
    public pc9 H;
    public final ArrayList I;
    public bxb a;
    public dxb b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public ch9 f;
    public ze2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public pc9 x;
    public pc9 y;

    public af2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.I = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fj6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        bm5 bm5Var = new bm5(context);
        bm5Var.setText(fj6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        pc9 pc9Var = new pc9(context, null);
        this.x = pc9Var;
        pc9Var.c(fj6.M0(2131754244, null), false, true);
        pc9 pc9Var2 = new pc9(context, null);
        this.y = pc9Var2;
        pc9Var2.c(fj6.M0(2131744786, null), false, true);
        pc9 pc9Var3 = new pc9(context, null);
        this.H = pc9Var3;
        pc9Var3.c(fj6.M0(2131747711, null), false, false);
        this.r.addView(bm5Var, euh.o(-1, -2));
        this.r.addView(this.x, euh.o(-1, -2));
        this.r.addView(this.y, euh.o(-1, -2));
        this.r.addView(this.H, euh.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final af2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final af2 af2Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final af2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final af2 af2Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final af2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final af2 af2Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                af2 af2Var2 = af2Var;
                                switch (b2) {
                                    case 0:
                                        af2Var2.i0(2, true);
                                        return;
                                    case 1:
                                        af2Var2.i0(1, true);
                                        return;
                                    default:
                                        af2Var2.i0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        pc9 pc9Var4 = this.x;
        int i = yle.X5;
        int v0 = yle.v0(null, i, false);
        int i2 = yle.c6;
        ane.R(pc9Var4, yle.e0(v0, yle.v0(null, i2, false)), ane.M(i), ane.M(i2), null);
        ane.R(this.y, yle.e0(yle.v0(null, i, false), yle.v0(null, i2, false)), ane.M(i), ane.M(i2), null);
        ane.R(this.H, yle.e0(yle.v0(null, i, false), yle.v0(null, i2, false)), ane.M(i), ane.M(i2), null);
        i0(this.w, false);
        ch9 ch9Var = new ch9(context, null);
        this.f = ch9Var;
        ch9Var.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.f;
        ze2 ze2Var = new ze2((byte) 0, context, this);
        this.h = ze2Var;
        ch9Var2.setAdapter(ze2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, euh.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ex7.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == ex7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                lr5 lr5Var = this.parentLayout;
                if (lr5Var != null && lr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 4), yle.X5, yle.A6, yle.t6, yle.c6, yle.U6, yle.v6, yle.j7, yle.Z5, yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
    }

    public final void i0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                pc9 pc9Var = (pc9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                pc9Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        lsb lsbVar = (lsb) obj;
                        if (lsbVar.reaction.equals("👍") || lsbVar.reaction.equals("👎")) {
                            this.d.add(lsbVar.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((lsb) arrayList2.get(0)).reaction);
                        this.d.add(((lsb) arrayList2.get(1)).reaction);
                    }
                }
                ze2 ze2Var = this.h;
                if (ze2Var != null && z) {
                    ze2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                ze2 ze2Var2 = this.h;
                if (ze2Var2 != null && z) {
                    ze2Var2.q(2, arrayList2.size() + 1);
                }
            }
            ze2 ze2Var3 = this.h;
            if (ze2Var3 != null && z) {
                ze2Var3.g(1);
            }
            ze2 ze2Var4 = this.h;
            if (ze2Var4 != null && !z) {
                ze2Var4.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        mk7 messagesController = getMessagesController();
        long j = this.c;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            bxb S = cn7.c0(this.currentAccount).S(j);
            this.a = S;
            if (S != null) {
                getMessagesController().f4(this.a, true);
                if (this.b == null) {
                    dxb J0 = cn7.c0(this.currentAccount).J0(this.c, qe2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = J0;
                    if (J0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, ex7.e5);
        getNotificationCenter().b(this, ex7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mk7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        long j = this.c;
        tLMethod.peer = messagesController.n1(-j);
        if (i == 2) {
            tLMethod.available_reactions = new TLObject();
        } else if (i == 0) {
            tLMethod.available_reactions = new TLObject();
        } else {
            bzb bzbVar = new bzb();
            tLMethod.available_reactions = bzbVar;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                bzbVar.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod, new eg7(messagesController, j, (Object) tLMethod, (byte) 7));
        getNotificationCenter().n(this, ex7.e5);
        getNotificationCenter().n(this, ex7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
