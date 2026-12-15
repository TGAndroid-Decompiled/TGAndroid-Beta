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
public final class lf2 extends e implements qv7 {
    public nb9 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public gg9 f;
    public kf2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public nb9 x;
    public nb9 y;

    public lf2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void b0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                nb9 nb9Var = (nb9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                nb9Var.a(z2, z);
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
                kf2 kf2Var = this.h;
                if (kf2Var != null && z) {
                    kf2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                kf2 kf2Var2 = this.h;
                if (kf2Var2 != null && z) {
                    kf2Var2.q(2, arrayList2.size() + 1);
                }
            }
            kf2 kf2Var3 = this.h;
            if (kf2Var3 != null && z) {
                kf2Var3.g(1);
            }
            kf2 kf2Var4 = this.h;
            if (kf2Var4 != null && !z) {
                kf2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131746029, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        yl5 yl5Var = new yl5(context);
        yl5Var.setText(ki6.M0(2131753745, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        nb9 nb9Var = new nb9(context, null);
        this.x = nb9Var;
        nb9Var.c(ki6.M0(2131754276, null), false, true);
        nb9 nb9Var2 = new nb9(context, null);
        this.y = nb9Var2;
        nb9Var2.c(ki6.M0(2131744926, null), false, true);
        nb9 nb9Var3 = new nb9(context, null);
        this.E = nb9Var3;
        nb9Var3.c(ki6.M0(2131747821, null), false, false);
        this.r.addView(yl5Var, l3f.o(-1, -2));
        this.r.addView(this.x, l3f.o(-1, -2));
        this.r.addView(this.y, l3f.o(-1, -2));
        this.r.addView(this.E, l3f.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final lf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final lf2 lf2Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final lf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final lf2 lf2Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final lf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final lf2 lf2Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                lf2 lf2Var2 = lf2Var;
                                switch (b2) {
                                    case 0:
                                        lf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        lf2Var2.b0(1, true);
                                        return;
                                    default:
                                        lf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        nb9 nb9Var4 = this.x;
        int i = gyb.X5;
        int v0 = gyb.v0(null, i, false);
        int i2 = gyb.c6;
        izb.R(nb9Var4, gyb.d0(v0, gyb.v0(null, i2, false)), izb.M(i), izb.M(i2), null);
        izb.R(this.y, gyb.d0(gyb.v0(null, i, false), gyb.v0(null, i2, false)), izb.M(i), izb.M(i2), null);
        izb.R(this.E, gyb.d0(gyb.v0(null, i, false), gyb.v0(null, i2, false)), izb.M(i), izb.M(i2), null);
        b0(this.w, false);
        gg9 gg9Var = new gg9(context, null);
        this.f = gg9Var;
        gg9Var.setLayoutManager(new qb6());
        gg9 gg9Var2 = this.f;
        kf2 kf2Var = new kf2(this, context);
        this.h = kf2Var;
        gg9Var2.setAdapter(kf2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, l3f.g());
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
            if (i == uv7.a5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == uv7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                ir5 ir5Var = this.parentLayout;
                if (ir5Var != null && ir5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 4), gyb.X5, gyb.A6, gyb.t6, gyb.c6, gyb.U6, gyb.v6, gyb.j7, gyb.Z5, gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        oj7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = cm7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull H0 = cm7.a0(this.currentAccount).H0(this.c, bf2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = H0;
                    if (H0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, uv7.a5);
        getNotificationCenter().b(this, uv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        oj7 messagesController = getMessagesController();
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new gf7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, uv7.a5);
        getNotificationCenter().n(this, uv7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
