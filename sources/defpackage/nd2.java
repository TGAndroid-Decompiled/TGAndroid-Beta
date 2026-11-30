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
public final class nd2 extends e implements hq7 {
    public w59 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public ra9 f;
    public md2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public w59 x;
    public w59 y;

    public nd2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void Z(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                w59 w59Var = (w59) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                w59Var.a(z2, z);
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
                md2 md2Var = this.h;
                if (md2Var != null && z) {
                    md2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                md2 md2Var2 = this.h;
                if (md2Var2 != null && z) {
                    md2Var2.q(2, arrayList2.size() + 1);
                }
            }
            md2 md2Var3 = this.h;
            if (md2Var3 != null && z) {
                md2Var3.g(1);
            }
            md2 md2Var4 = this.h;
            if (md2Var4 != null && !z) {
                md2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xd6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        oh5 oh5Var = new oh5(context);
        oh5Var.setText(xd6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        w59 w59Var = new w59(context, null);
        this.x = w59Var;
        w59Var.c(xd6.M0(2131754276, null), false, true);
        w59 w59Var2 = new w59(context, null);
        this.y = w59Var2;
        w59Var2.c(xd6.M0(2131745012, null), false, true);
        w59 w59Var3 = new w59(context, null);
        this.E = w59Var3;
        w59Var3.c(xd6.M0(2131747898, null), false, false);
        this.r.addView(oh5Var, rwe.o(-1, -2));
        this.r.addView(this.x, rwe.o(-1, -2));
        this.r.addView(this.y, rwe.o(-1, -2));
        this.r.addView(this.E, rwe.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final nd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final nd2 nd2Var = this.b;
                switch (b) {
                    case 0:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final nd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final nd2 nd2Var = this.b;
                switch (b) {
                    case 0:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final nd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final nd2 nd2Var = this.b;
                switch (b) {
                    case 0:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nd2 nd2Var2 = nd2Var;
                                switch (b2) {
                                    case 0:
                                        nd2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        nd2Var2.Z(1, true);
                                        return;
                                    default:
                                        nd2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        w59 w59Var4 = this.x;
        int i = xrb.d6;
        int w0 = xrb.w0(null, i, false);
        int i2 = xrb.i6;
        vsb.R(w59Var4, xrb.g0(w0, xrb.w0(null, i2, false)), vsb.M(i), vsb.M(i2), null);
        vsb.R(this.y, xrb.g0(xrb.w0(null, i, false), xrb.w0(null, i2, false)), vsb.M(i), vsb.M(i2), null);
        vsb.R(this.E, xrb.g0(xrb.w0(null, i, false), xrb.w0(null, i2, false)), vsb.M(i), vsb.M(i2), null);
        Z(this.w, false);
        ra9 ra9Var = new ra9(context, null);
        this.f = ra9Var;
        ra9Var.setLayoutManager(new e76());
        ra9 ra9Var2 = this.f;
        md2 md2Var = new md2(this, context);
        this.h = md2Var;
        ra9Var2.setAdapter(md2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, rwe.g());
        this.f.u1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == lq7.Y4) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == lq7.y1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                zm5 zm5Var = this.parentLayout;
                if (zm5Var != null && zm5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 4), xrb.d6, xrb.G6, xrb.z6, xrb.i6, xrb.a7, xrb.B6, xrb.p7, xrb.f6, xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ef7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = uh7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().a4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = uh7.a0(this.currentAccount).F0(this.c, gd2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, lq7.Y4);
        getNotificationCenter().b(this, lq7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ef7 messagesController = getMessagesController();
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new za7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, lq7.Y4);
        getNotificationCenter().n(this, lq7.y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
