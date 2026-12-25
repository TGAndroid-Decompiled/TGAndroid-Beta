package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_setChatAvailableReactions;
import org.telegram.ui.ActionBar.e;
public final class ph2 extends e implements r28 {
    public cj9 H;
    public final ArrayList I;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public un9 f;
    public oh2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public cj9 x;
    public cj9 y;

    public ph2(Bundle bundle) {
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
        this.simpleActionBar.setTitle(uo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        tr5 tr5Var = new tr5(context);
        tr5Var.setText(uo6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        cj9 cj9Var = new cj9(context, null);
        this.x = cj9Var;
        cj9Var.c(uo6.M0(2131754244, null), false, true);
        cj9 cj9Var2 = new cj9(context, null);
        this.y = cj9Var2;
        cj9Var2.c(uo6.M0(2131744819, null), false, true);
        cj9 cj9Var3 = new cj9(context, null);
        this.H = cj9Var3;
        cj9Var3.c(uo6.M0(2131747744, null), false, false);
        this.r.addView(tr5Var, eff.o(-1, -2));
        this.r.addView(this.x, eff.o(-1, -2));
        this.r.addView(this.y, eff.o(-1, -2));
        this.r.addView(this.H, eff.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ph2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ph2 ph2Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ph2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ph2 ph2Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final ph2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ph2 ph2Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ph2 ph2Var2 = ph2Var;
                                switch (b2) {
                                    case 0:
                                        ph2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ph2Var2.h0(1, true);
                                        return;
                                    default:
                                        ph2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        cj9 cj9Var4 = this.x;
        int i = d7c.X5;
        int v0 = d7c.v0(null, i, false);
        int i2 = d7c.c6;
        f8c.R(cj9Var4, d7c.e0(v0, d7c.v0(null, i2, false)), f8c.M(i), f8c.M(i2), null);
        f8c.R(this.y, d7c.e0(d7c.v0(null, i, false), d7c.v0(null, i2, false)), f8c.M(i), f8c.M(i2), null);
        f8c.R(this.H, d7c.e0(d7c.v0(null, i, false), d7c.v0(null, i2, false)), f8c.M(i), f8c.M(i2), null);
        h0(this.w, false);
        un9 un9Var = new un9(context, null);
        this.f = un9Var;
        un9Var.setLayoutManager(new bi6());
        un9 un9Var2 = this.f;
        oh2 oh2Var = new oh2(this, context);
        this.h = oh2Var;
        un9Var2.setAdapter(oh2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, eff.g());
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
            if (i == v28.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == v28.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                dx5 dx5Var = this.parentLayout;
                if (dx5Var != null && dx5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 4), d7c.X5, d7c.A6, d7c.t6, d7c.c6, d7c.U6, d7c.v6, d7c.j7, d7c.Z5, d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
    }

    public final void h0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                cj9 cj9Var = (cj9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                cj9Var.a(z2, z);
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
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals("👍") || tL_availableReaction.reaction.equals("👎")) {
                            this.d.add(tL_availableReaction.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(0)).reaction);
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(1)).reaction);
                    }
                }
                oh2 oh2Var = this.h;
                if (oh2Var != null && z) {
                    oh2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                oh2 oh2Var2 = this.h;
                if (oh2Var2 != null && z) {
                    oh2Var2.q(2, arrayList2.size() + 1);
                }
            }
            oh2 oh2Var3 = this.h;
            if (oh2Var3 != null && z) {
                oh2Var3.g(1);
            }
            oh2 oh2Var4 = this.h;
            if (oh2Var4 != null && !z) {
                oh2Var4.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        cq7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            TLRPC.Chat Q = qs7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().g4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull H0 = qs7.a0(this.currentAccount).H0(this.c, fh2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = H0;
                    if (H0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, v28.e5);
        getNotificationCenter().b(this, v28.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cq7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = new TLMethod_messages_setChatAvailableReactions();
        long j = this.c;
        tLMethod_messages_setChatAvailableReactions.peer = messagesController.n1(-j);
        if (i == 2) {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tLMethod_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tLMethod_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod_messages_setChatAvailableReactions, new rl7(messagesController, j, tLMethod_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, v28.e5);
        getNotificationCenter().n(this, v28.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
