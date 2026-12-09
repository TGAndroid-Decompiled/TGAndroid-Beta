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
public final class df2 extends e implements zu7 {
    public pa9 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public hf9 f;
    public cf2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public pa9 x;
    public pa9 y;

    public df2(Bundle bundle) {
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
                pa9 pa9Var = (pa9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                pa9Var.a(z2, z);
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
                cf2 cf2Var = this.h;
                if (cf2Var != null && z) {
                    cf2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                cf2 cf2Var2 = this.h;
                if (cf2Var2 != null && z) {
                    cf2Var2.q(2, arrayList2.size() + 1);
                }
            }
            cf2 cf2Var3 = this.h;
            if (cf2Var3 != null && z) {
                cf2Var3.g(1);
            }
            cf2 cf2Var4 = this.h;
            if (cf2Var4 != null && !z) {
                cf2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(kh6.M0(2131746053, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 26));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        zk5 zk5Var = new zk5(context);
        zk5Var.setText(kh6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        pa9 pa9Var = new pa9(context, null);
        this.x = pa9Var;
        pa9Var.c(kh6.M0(2131754276, null), false, true);
        pa9 pa9Var2 = new pa9(context, null);
        this.y = pa9Var2;
        pa9Var2.c(kh6.M0(2131744956, null), false, true);
        pa9 pa9Var3 = new pa9(context, null);
        this.E = pa9Var3;
        pa9Var3.c(kh6.M0(2131747845, null), false, false);
        this.r.addView(zk5Var, k1f.o(-1, -2));
        this.r.addView(this.x, k1f.o(-1, -2));
        this.r.addView(this.y, k1f.o(-1, -2));
        this.r.addView(this.E, k1f.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final df2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final df2 df2Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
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
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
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
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final df2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final df2 df2Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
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
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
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
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final df2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final df2 df2Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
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
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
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
                                df2 df2Var2 = df2Var;
                                switch (b2) {
                                    case 0:
                                        df2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        df2Var2.a0(1, true);
                                        return;
                                    default:
                                        df2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        pa9 pa9Var4 = this.x;
        int i = nwb.d6;
        int x0 = nwb.x0(null, i, false);
        int i2 = nwb.i6;
        lxb.R(pa9Var4, nwb.g0(x0, nwb.x0(null, i2, false)), lxb.M(i), lxb.M(i2), null);
        lxb.R(this.y, nwb.g0(nwb.x0(null, i, false), nwb.x0(null, i2, false)), lxb.M(i), lxb.M(i2), null);
        lxb.R(this.E, nwb.g0(nwb.x0(null, i, false), nwb.x0(null, i2, false)), lxb.M(i), lxb.M(i2), null);
        a0(this.w, false);
        hf9 hf9Var = new hf9(context, null);
        this.f = hf9Var;
        hf9Var.setLayoutManager(new ra6());
        hf9 hf9Var2 = this.f;
        cf2 cf2Var = new cf2(this, context);
        this.h = cf2Var;
        hf9Var2.setAdapter(cf2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, k1f.g());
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
            if (i == dv7.a5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == dv7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                jq5 jq5Var = this.parentLayout;
                if (jq5Var != null && jq5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 4), nwb.d6, nwb.G6, nwb.z6, nwb.i6, nwb.a7, nwb.B6, nwb.p7, nwb.f6, nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        xi7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = ml7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = ml7.a0(this.currentAccount).F0(this.c, we2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, dv7.a5);
        getNotificationCenter().b(this, dv7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xi7 messagesController = getMessagesController();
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new pe7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, dv7.a5);
        getNotificationCenter().n(this, dv7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
