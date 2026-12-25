package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f27 implements RequestDelegate {
    public final byte a;
    public final i57 b;

    public f27(i57 i57Var, byte b) {
        this.a = b;
        this.b = i57Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i57 i57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    cn.g3(new i27(i57Var, (byte) 11));
                    return;
                }
                i57Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                cn.g3(new i27(i57Var, (byte) 12));
                return;
            case 2:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                cn.g3(new z47((Object) i57Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
            case 4:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    cn.g3(new e27(i57Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 0));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    i57Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
