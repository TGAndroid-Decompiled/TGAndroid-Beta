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
public final class ue2 extends e implements as7 {
    public s79 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public mc9 f;
    public te2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public s79 x;
    public s79 y;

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
                s79 s79Var = (s79) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                s79Var.a(z2, z);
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
        this.simpleActionBar.setTitle(pf6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        gj5 gj5Var = new gj5(context);
        gj5Var.setText(pf6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        s79 s79Var = new s79(context, null);
        this.x = s79Var;
        s79Var.c(pf6.M0(2131754276, null), false, true);
        s79 s79Var2 = new s79(context, null);
        this.y = s79Var2;
        s79Var2.c(pf6.M0(2131745007, null), false, true);
        s79 s79Var3 = new s79(context, null);
        this.E = s79Var3;
        s79Var3.c(pf6.M0(2131747893, null), false, false);
        this.r.addView(gj5Var, tye.o(-1, -2));
        this.r.addView(this.x, tye.o(-1, -2));
        this.r.addView(this.y, tye.o(-1, -2));
        this.r.addView(this.E, tye.o(-1, -2));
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
        s79 s79Var4 = this.x;
        int i = xtb.d6;
        int w0 = xtb.w0(null, i, false);
        int i2 = xtb.i6;
        vub.R(s79Var4, xtb.g0(w0, xtb.w0(null, i2, false)), vub.M(i), vub.M(i2), null);
        vub.R(this.y, xtb.g0(xtb.w0(null, i, false), xtb.w0(null, i2, false)), vub.M(i), vub.M(i2), null);
        vub.R(this.E, xtb.g0(xtb.w0(null, i, false), xtb.w0(null, i2, false)), vub.M(i), vub.M(i2), null);
        a0(this.w, false);
        mc9 mc9Var = new mc9(context, null);
        this.f = mc9Var;
        mc9Var.setLayoutManager(new v86());
        mc9 mc9Var2 = this.f;
        te2 te2Var = new te2(this, context);
        this.h = te2Var;
        mc9Var2.setAdapter(te2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, tye.g());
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
            if (i == es7.Y4) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == es7.y1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                ro5 ro5Var = this.parentLayout;
                if (ro5Var != null && ro5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v5f.a(new r10(this, (byte) 4), xtb.d6, xtb.G6, xtb.z6, xtb.i6, xtb.a7, xtb.B6, xtb.p7, xtb.f6, xtb.g6, xtb.O6, xtb.P6, xtb.Q6, xtb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        zg7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = pj7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().Z3(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = pj7.a0(this.currentAccount).F0(this.c, ne2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, es7.Y4);
        getNotificationCenter().b(this, es7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zg7 messagesController = getMessagesController();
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new sc7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, es7.Y4);
        getNotificationCenter().n(this, es7.y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
