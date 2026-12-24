package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qw6 implements RequestDelegate {
    public final byte a;
    public final uz6 b;

    public qw6(uz6 uz6Var, byte b) {
        this.a = b;
        this.b = uz6Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    bm.g3(new tw6(uz6Var, (byte) 11));
                    return;
                }
                uz6Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                bm.g3(new tw6(uz6Var, (byte) 12));
                return;
            case 2:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                bm.g3(new lz6((Object) uz6Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
            case 4:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    bm.g3(new pw6(uz6Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 0));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    uz6Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
