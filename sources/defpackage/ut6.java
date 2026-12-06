package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ut6 implements RequestDelegate {
    public final byte a;
    public final yw6 b;

    public ut6(yw6 yw6Var, byte b) {
        this.a = b;
        this.b = yw6Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    ul.e3(new xt6(yw6Var, (byte) 11));
                    return;
                }
                yw6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                ul.e3(new xt6(yw6Var, (byte) 12));
                return;
            case 2:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                ul.e3(new rw6((Object) yw6Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
            case 4:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    ul.e3(new bu6(yw6Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 4));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    yw6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
