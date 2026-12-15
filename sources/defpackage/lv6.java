package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lv6 implements RequestDelegate {
    public final byte a;
    public final py6 b;

    public lv6(py6 py6Var, byte b) {
        this.a = b;
        this.b = py6Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final py6 py6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        py6 py6Var2 = py6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var3 = py6Var;
                                    py6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    py6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    py6Var3.getUserConfig().u(false);
                                    py6Var3.u1(py6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (py6Var3.currentAccount == dlc.t0) {
                                            py6Var3.n1(st5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    py6Var2.getMessagesStorage().a.b(new ov6(py6Var2, (byte) 13));
                                    py6Var2.g0[0].clear();
                                    rv7.f(py6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var4 = py6Var;
                                    py6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    py6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    py6Var4.getUserConfig().u(false);
                                    py6Var4.u1(py6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    py6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    py6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var5 = py6Var;
                                    py6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    py6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    py6Var5.getUserConfig().u(false);
                                    py6Var5.u1(py6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var6 = py6Var;
                                    py6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    py6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    py6Var6.getUserConfig().u(false);
                                    py6Var6.u1(py6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    bm.f3(new ov6(py6Var, (byte) 11));
                    return;
                }
                py6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                bm.f3(new ov6(py6Var, (byte) 12));
                return;
            case 2:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        py6 py6Var2 = py6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var3 = py6Var;
                                    py6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    py6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    py6Var3.getUserConfig().u(false);
                                    py6Var3.u1(py6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (py6Var3.currentAccount == dlc.t0) {
                                            py6Var3.n1(st5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    py6Var2.getMessagesStorage().a.b(new ov6(py6Var2, (byte) 13));
                                    py6Var2.g0[0].clear();
                                    rv7.f(py6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var4 = py6Var;
                                    py6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    py6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    py6Var4.getUserConfig().u(false);
                                    py6Var4.u1(py6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    py6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    py6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var5 = py6Var;
                                    py6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    py6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    py6Var5.getUserConfig().u(false);
                                    py6Var5.u1(py6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var6 = py6Var;
                                    py6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    py6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    py6Var6.getUserConfig().u(false);
                                    py6Var6.u1(py6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                bm.f3(new iy6(py6Var, tL_error, tLObject, (byte) 0));
                return;
            case 4:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        py6 py6Var2 = py6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var3 = py6Var;
                                    py6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    py6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    py6Var3.getUserConfig().u(false);
                                    py6Var3.u1(py6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (py6Var3.currentAccount == dlc.t0) {
                                            py6Var3.n1(st5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    py6Var2.getMessagesStorage().a.b(new ov6(py6Var2, (byte) 13));
                                    py6Var2.g0[0].clear();
                                    rv7.f(py6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var4 = py6Var;
                                    py6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    py6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    py6Var4.getUserConfig().u(false);
                                    py6Var4.u1(py6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    py6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    py6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var5 = py6Var;
                                    py6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    py6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    py6Var5.getUserConfig().u(false);
                                    py6Var5.u1(py6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var6 = py6Var;
                                    py6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    py6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    py6Var6.getUserConfig().u(false);
                                    py6Var6.u1(py6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        py6 py6Var2 = py6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var3 = py6Var;
                                    py6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    py6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    py6Var3.getUserConfig().u(false);
                                    py6Var3.u1(py6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (py6Var3.currentAccount == dlc.t0) {
                                            py6Var3.n1(st5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    py6Var2.getMessagesStorage().a.b(new ov6(py6Var2, (byte) 13));
                                    py6Var2.g0[0].clear();
                                    rv7.f(py6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var4 = py6Var;
                                    py6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    py6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    py6Var4.getUserConfig().u(false);
                                    py6Var4.u1(py6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    py6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    py6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var5 = py6Var;
                                    py6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    py6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    py6Var5.getUserConfig().u(false);
                                    py6Var5.u1(py6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var6 = py6Var;
                                    py6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    py6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    py6Var6.getUserConfig().u(false);
                                    py6Var6.u1(py6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        py6 py6Var2 = py6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var3 = py6Var;
                                    py6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    py6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    py6Var3.getUserConfig().u(false);
                                    py6Var3.u1(py6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (py6Var3.currentAccount == dlc.t0) {
                                            py6Var3.n1(st5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    py6Var2.getMessagesStorage().a.b(new ov6(py6Var2, (byte) 13));
                                    py6Var2.g0[0].clear();
                                    rv7.f(py6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var4 = py6Var;
                                    py6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    py6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    py6Var4.getUserConfig().u(false);
                                    py6Var4.u1(py6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    py6Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    py6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var5 = py6Var;
                                    py6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    py6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    py6Var5.getUserConfig().u(false);
                                    py6Var5.u1(py6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var6 = py6Var;
                                    py6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    py6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    py6Var6.getUserConfig().u(false);
                                    py6Var6.u1(py6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    bm.f3(new sv6(py6Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 4));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    py6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        py6 py6Var2 = py6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var3 = py6Var;
                                    py6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    py6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    py6Var3.getUserConfig().u(false);
                                    py6Var3.u1(py6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (py6Var3.currentAccount == dlc.t0) {
                                            py6Var3.n1(st5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    py6Var2.getMessagesStorage().a.b(new ov6(py6Var2, (byte) 13));
                                    py6Var2.g0[0].clear();
                                    rv7.f(py6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var4 = py6Var;
                                    py6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    py6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    py6Var4.getUserConfig().u(false);
                                    py6Var4.u1(py6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    py6Var2.z1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    py6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var5 = py6Var;
                                    py6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    py6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    py6Var5.getUserConfig().u(false);
                                    py6Var5.u1(py6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    py6Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    py6 py6Var6 = py6Var;
                                    py6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    py6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    py6Var6.getUserConfig().u(false);
                                    py6Var6.u1(py6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
