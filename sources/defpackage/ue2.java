package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ue2 extends e implements zr7 {
    public r79 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public lc9 f;
    public te2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public r79 x;
    public r79 y;

    public ue2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void a0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                r79 r79Var = (r79) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                r79Var.a(z2, z);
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
                te2 te2Var = this.h;
                if (te2Var != null && z) {
                    te2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                te2 te2Var2 = this.h;
                if (te2Var2 != null && z) {
                    te2Var2.q(2, arrayList2.size() + 1);
                }
            }
            te2 te2Var3 = this.h;
            if (te2Var3 != null && z) {
                te2Var3.g(1);
            }
            te2 te2Var4 = this.h;
            if (te2Var4 != null && !z) {
                te2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(of6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        fj5 fj5Var = new fj5(context);
        fj5Var.setText(of6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        r79 r79Var = new r79(context, null);
        this.x = r79Var;
        r79Var.c(of6.M0(2131754276, null), false, true);
        r79 r79Var2 = new r79(context, null);
        this.y = r79Var2;
        r79Var2.c(of6.M0(2131745007, null), false, true);
        r79 r79Var3 = new r79(context, null);
        this.E = r79Var3;
        r79Var3.c(of6.M0(2131747893, null), false, false);
        this.r.addView(fj5Var, sye.o(-1, -2));
        this.r.addView(this.x, sye.o(-1, -2));
        this.r.addView(this.y, sye.o(-1, -2));
        this.r.addView(this.E, sye.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ue2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ue2 ue2Var = this.b;
                switch (b) {
                    case 0:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ue2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ue2 ue2Var = this.b;
                switch (b) {
                    case 0:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final ue2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ue2 ue2Var = this.b;
                switch (b) {
                    case 0:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        r79 r79Var4 = this.x;
        int i = wtb.d6;
        int w0 = wtb.w0(null, i, false);
        int i2 = wtb.i6;
        uub.R(r79Var4, wtb.g0(w0, wtb.w0(null, i2, false)), uub.M(i), uub.M(i2), null);
        uub.R(this.y, wtb.g0(wtb.w0(null, i, false), wtb.w0(null, i2, false)), uub.M(i), uub.M(i2), null);
        uub.R(this.E, wtb.g0(wtb.w0(null, i, false), wtb.w0(null, i2, false)), uub.M(i), uub.M(i2), null);
        a0(this.w, false);
        lc9 lc9Var = new lc9(context, null);
        this.f = lc9Var;
        lc9Var.setLayoutManager(new u86());
        lc9 lc9Var2 = this.f;
        te2 te2Var = new te2(this, context);
        this.h = te2Var;
        lc9Var2.setAdapter(te2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, sye.g());
        this.f.y1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ds7.Y4) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == ds7.y1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                qo5 qo5Var = this.parentLayout;
                if (qo5Var != null && qo5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new r10(this, (byte) 4), wtb.d6, wtb.G6, wtb.z6, wtb.i6, wtb.a7, wtb.B6, wtb.p7, wtb.f6, wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        yg7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = oj7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().Z3(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = oj7.a0(this.currentAccount).F0(this.c, ne2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, ds7.Y4);
        getNotificationCenter().b(this, ds7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yg7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        long j = this.c;
        tL_messages_setChatAvailableReactions.peer = messagesController.j1(-j);
        if (i == 2) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new rc7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, ds7.Y4);
        getNotificationCenter().n(this, ds7.y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
