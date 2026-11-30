package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mr6 implements RequestDelegate {
    public final byte a;
    public final qu6 b;

    public mr6(qu6 qu6Var, byte b) {
        this.a = b;
        this.b = qu6Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        qu6 qu6Var2 = qu6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var3 = qu6Var;
                                    qu6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qu6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qu6Var3.getUserConfig().u(false);
                                    qu6Var3.u1(qu6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qu6Var3.currentAccount == wec.t0) {
                                            qu6Var3.n1(mp5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qu6Var2.getMessagesStorage().a.c(new pr6(qu6Var2, (byte) 13));
                                    qu6Var2.g0[0].clear();
                                    lq7.f(qu6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var4 = qu6Var;
                                    qu6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qu6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qu6Var4.getUserConfig().u(false);
                                    qu6Var4.u1(qu6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var4.getNotificationCenter().k(194, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qu6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qu6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var5 = qu6Var;
                                    qu6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qu6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qu6Var5.getUserConfig().u(false);
                                    qu6Var5.u1(qu6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var5.getNotificationCenter().k(195, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var6 = qu6Var;
                                    qu6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qu6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qu6Var6.getUserConfig().u(false);
                                    qu6Var6.u1(qu6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    hl.d3(new pr6(qu6Var, (byte) 11));
                    return;
                }
                qu6Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                hl.d3(new pr6(qu6Var, (byte) 12));
                return;
            case 2:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        qu6 qu6Var2 = qu6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var3 = qu6Var;
                                    qu6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qu6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qu6Var3.getUserConfig().u(false);
                                    qu6Var3.u1(qu6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qu6Var3.currentAccount == wec.t0) {
                                            qu6Var3.n1(mp5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qu6Var2.getMessagesStorage().a.c(new pr6(qu6Var2, (byte) 13));
                                    qu6Var2.g0[0].clear();
                                    lq7.f(qu6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var4 = qu6Var;
                                    qu6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qu6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qu6Var4.getUserConfig().u(false);
                                    qu6Var4.u1(qu6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var4.getNotificationCenter().k(194, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qu6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qu6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var5 = qu6Var;
                                    qu6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qu6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qu6Var5.getUserConfig().u(false);
                                    qu6Var5.u1(qu6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var5.getNotificationCenter().k(195, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var6 = qu6Var;
                                    qu6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qu6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qu6Var6.getUserConfig().u(false);
                                    qu6Var6.u1(qu6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                hl.d3(new ju6(qu6Var, tL_error, tLObject, (byte) 0));
                return;
            case 4:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        qu6 qu6Var2 = qu6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var3 = qu6Var;
                                    qu6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qu6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qu6Var3.getUserConfig().u(false);
                                    qu6Var3.u1(qu6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qu6Var3.currentAccount == wec.t0) {
                                            qu6Var3.n1(mp5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qu6Var2.getMessagesStorage().a.c(new pr6(qu6Var2, (byte) 13));
                                    qu6Var2.g0[0].clear();
                                    lq7.f(qu6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var4 = qu6Var;
                                    qu6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qu6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qu6Var4.getUserConfig().u(false);
                                    qu6Var4.u1(qu6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var4.getNotificationCenter().k(194, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qu6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qu6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var5 = qu6Var;
                                    qu6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qu6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qu6Var5.getUserConfig().u(false);
                                    qu6Var5.u1(qu6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var5.getNotificationCenter().k(195, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var6 = qu6Var;
                                    qu6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qu6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qu6Var6.getUserConfig().u(false);
                                    qu6Var6.u1(qu6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        qu6 qu6Var2 = qu6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var3 = qu6Var;
                                    qu6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qu6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qu6Var3.getUserConfig().u(false);
                                    qu6Var3.u1(qu6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qu6Var3.currentAccount == wec.t0) {
                                            qu6Var3.n1(mp5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qu6Var2.getMessagesStorage().a.c(new pr6(qu6Var2, (byte) 13));
                                    qu6Var2.g0[0].clear();
                                    lq7.f(qu6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var4 = qu6Var;
                                    qu6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qu6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qu6Var4.getUserConfig().u(false);
                                    qu6Var4.u1(qu6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var4.getNotificationCenter().k(194, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qu6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qu6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var5 = qu6Var;
                                    qu6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qu6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qu6Var5.getUserConfig().u(false);
                                    qu6Var5.u1(qu6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var5.getNotificationCenter().k(195, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var6 = qu6Var;
                                    qu6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qu6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qu6Var6.getUserConfig().u(false);
                                    qu6Var6.u1(qu6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        qu6 qu6Var2 = qu6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var3 = qu6Var;
                                    qu6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qu6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qu6Var3.getUserConfig().u(false);
                                    qu6Var3.u1(qu6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qu6Var3.currentAccount == wec.t0) {
                                            qu6Var3.n1(mp5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qu6Var2.getMessagesStorage().a.c(new pr6(qu6Var2, (byte) 13));
                                    qu6Var2.g0[0].clear();
                                    lq7.f(qu6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var4 = qu6Var;
                                    qu6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qu6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qu6Var4.getUserConfig().u(false);
                                    qu6Var4.u1(qu6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var4.getNotificationCenter().k(194, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qu6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qu6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var5 = qu6Var;
                                    qu6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qu6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qu6Var5.getUserConfig().u(false);
                                    qu6Var5.u1(qu6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var5.getNotificationCenter().k(195, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var6 = qu6Var;
                                    qu6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qu6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qu6Var6.getUserConfig().u(false);
                                    qu6Var6.u1(qu6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    hl.d3(new tr6(qu6Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 4));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    qu6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        qu6 qu6Var2 = qu6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var3 = qu6Var;
                                    qu6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qu6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qu6Var3.getUserConfig().u(false);
                                    qu6Var3.u1(qu6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qu6Var3.currentAccount == wec.t0) {
                                            qu6Var3.n1(mp5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qu6Var2.getMessagesStorage().a.c(new pr6(qu6Var2, (byte) 13));
                                    qu6Var2.g0[0].clear();
                                    lq7.f(qu6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var4 = qu6Var;
                                    qu6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qu6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qu6Var4.getUserConfig().u(false);
                                    qu6Var4.u1(qu6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var4.getNotificationCenter().k(194, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qu6Var2.z1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qu6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var5 = qu6Var;
                                    qu6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qu6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qu6Var5.getUserConfig().u(false);
                                    qu6Var5.u1(qu6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qu6Var5.getNotificationCenter().k(195, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qu6 qu6Var6 = qu6Var;
                                    qu6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qu6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qu6Var6.getUserConfig().u(false);
                                    qu6Var6.u1(qu6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
