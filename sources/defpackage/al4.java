package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class al4 implements ihc {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public al4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, k85 k85Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = k85Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction;
        mm0 mm0Var;
        String str2;
        int[] iArr;
        p55 p55Var;
        p55 p55Var2;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                m33 m33Var = (m33) this.f;
                Context context = (Context) this.g;
                c96 c96Var = (c96) this.h;
                int i = this.b;
                TLRPC.TL_auth_firebasePnvIntent tL_auth_firebasePnvIntent = (TLRPC.TL_auth_firebasePnvIntent) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (tL_auth_firebasePnvIntent != null && tL_error == null) {
                        try {
                            str = cw0.x(new JSONArray().put(cw0.y("protocol", "openid4vp-v1-unsigned", "data", cw0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", tL_auth_firebasePnvIntent.nonce, "dcql_query", cw0.x(new JSONArray().put(new JSONObject(tL_auth_firebasePnvIntent.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            return;
                        }
                        qx4 qx4Var = new qx4(str);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(qx4Var);
                        ox4 ox4Var = new ox4(vm2.k(arrayList), false);
                        CancellationSignal cancellationSignal = new CancellationSignal();
                        runnableArr[0] = new lj4(cancellationSignal, (byte) 1);
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationSignal.cancel();
                            return;
                        } else {
                            m33Var.d(context, ox4Var, cancellationSignal, new hc((byte) 0), new bl4(cancellationToken, taskCompletionSource, c96Var, i, runnableArr));
                            return;
                        }
                    }
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                    return;
                }
                return;
            case 1:
                int i2 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.g;
                k85 k85Var = (k85) this.h;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    TLRPC.Update update = updates.update;
                    if (update instanceof TL_update.TL_updateSentWalletTransaction) {
                        tL_updateSentWalletTransaction = (TL_update.TL_updateSentWalletTransaction) update;
                    } else {
                        tL_updateSentWalletTransaction = null;
                    }
                    ArrayList<TLRPC.Update> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.Update update2 = arrayList2.get(i3);
                        i3++;
                        TLRPC.Update update3 = update2;
                        if (update3 instanceof TL_update.TL_updateSentWalletTransaction) {
                            tL_updateSentWalletTransaction = (TL_update.TL_updateSentWalletTransaction) update3;
                        }
                    }
                    Utilities.d.c(new me(i2, updates, (byte) 2));
                } else {
                    tL_updateSentWalletTransaction = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.M();
                }
                if (tL_updateSentWalletTransaction != null && !TextUtils.isEmpty(tL_updateSentWalletTransaction.msg_hash)) {
                    TLRPC.TL_widgetQueryTypeSentTransaction tL_widgetQueryTypeSentTransaction = new TLRPC.TL_widgetQueryTypeSentTransaction();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str3;
                    tL_userWallet.balance = cVar.A();
                    if (bArr2 != null) {
                        tL_userWallet.public_key = bArr;
                        tL_userWallet.state_init = bArr2;
                    }
                    tL_widgetQueryTypeSentTransaction.wallet = tL_userWallet;
                    String str4 = tL_updateSentWalletTransaction.msg_hash;
                    byte[] bArr3 = sendtransfer.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b = wrap.get();
                            int i4 = b & 7;
                            int i5 = wrap.get() & 255;
                            if (i4 >= 1) {
                                int i6 = 4;
                                if (i4 <= 4 && i5 >= 1) {
                                    char c = '\b';
                                    if (i5 <= 8) {
                                        int d = (int) m8f.d(i4, wrap);
                                        long d2 = m8f.d(i4, wrap);
                                        m8f.d(i4, wrap);
                                        m8f.d(i5, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) m8f.d(i4, wrap);
                                            if ((b & 128) != 0) {
                                                wrap.position((i5 * d) + wrap.position());
                                            }
                                            byte[][] bArr4 = new byte[d];
                                            int[][] iArr2 = new int[d];
                                            int[] iArr3 = new int[d];
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 < d) {
                                                    int i8 = wrap.get() & 255;
                                                    char c2 = c;
                                                    int i9 = wrap.get() & 255;
                                                    if (i8 <= i6) {
                                                        iArr3[i7] = i9;
                                                        byte[] bArr5 = new byte[(i9 + 1) / 2];
                                                        bArr4[i7] = bArr5;
                                                        wrap.get(bArr5);
                                                        iArr2[i7] = new int[i8];
                                                        int i10 = 0;
                                                        while (i10 < i8) {
                                                            int i11 = i10;
                                                            iArr2[i7][i11] = (int) m8f.d(i4, wrap);
                                                            int i12 = iArr2[i7][i11];
                                                            if (i12 > i7 && i12 < d) {
                                                                i10 = i11 + 1;
                                                            }
                                                        }
                                                        i7++;
                                                        i6 = 4;
                                                        c = c2;
                                                    }
                                                } else {
                                                    int[] iArr4 = new int[d];
                                                    byte[][] bArr6 = new byte[d];
                                                    for (int i13 = d - 1; i13 >= 0; i13--) {
                                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                        messageDigest.update((byte) iArr2[i13].length);
                                                        messageDigest.update((byte) iArr3[i13]);
                                                        messageDigest.update(bArr4[i13]);
                                                        for (int i14 : iArr2[i13]) {
                                                            iArr4[i13] = Math.max(iArr4[i13], iArr4[i14] + 1);
                                                            messageDigest.update((byte) (iArr4[i14] >> 8));
                                                            messageDigest.update((byte) iArr4[i14]);
                                                        }
                                                        for (int i15 : iArr2[i13]) {
                                                            messageDigest.update(bArr6[i15]);
                                                        }
                                                        bArr6[i13] = messageDigest.digest();
                                                    }
                                                    int b2 = m8f.b(bArr4[d3], iArr2[d3]);
                                                    if (b2 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        m8f.c(0, bArr7);
                                                        for (int i16 = 0; i16 < 267; i16++) {
                                                            int i17 = i16 + 4;
                                                            if (m8f.a(i17, bArr4[d3])) {
                                                                m8f.c(i17, bArr7);
                                                            }
                                                        }
                                                        m8f.c(276, bArr7);
                                                        m8f.c(277, bArr7);
                                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                        messageDigest2.update((byte) 1);
                                                        messageDigest2.update((byte) 69);
                                                        messageDigest2.update(bArr7);
                                                        messageDigest2.update((byte) (iArr4[b2] >> 8));
                                                        messageDigest2.update((byte) iArr4[b2]);
                                                        messageDigest2.update(bArr6[b2]);
                                                        str2 = Utilities.f(messageDigest2.digest()).toLowerCase(Locale.ROOT);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                    }
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.v(str2), 2);
                    }
                    tL_widgetQueryTypeSentTransaction.msg_hash = str4;
                    k85Var.d = false;
                    if (!k85Var.f) {
                        k85Var.f = true;
                        k85Var.b.d(tL_widgetQueryTypeSentTransaction);
                    }
                    if (!k85Var.e) {
                        k85Var.a.dismiss();
                        return;
                    }
                    return;
                }
                p31.c0(x75.z(tL_error2, "widget sendTransfer"));
                if (tL_error2 != null && tL_error2.code == 400) {
                    mm0Var = new mm0((byte) 13);
                } else {
                    mm0Var = new mm0((byte) 14);
                }
                k85Var.d = false;
                if (!k85Var.f) {
                    k85Var.f = true;
                    mm0Var.a(k85Var.b);
                }
                if (!k85Var.e) {
                    k85Var.a.dismiss();
                    return;
                }
                return;
            default:
                Context context2 = (Context) this.g;
                int i18 = this.b;
                vsb vsbVar = (vsb) this.d;
                p31 p31Var = (p31) this.e;
                Boolean bool = (Boolean) this.f;
                ihc ihcVar = (ihc) this.h;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((phc) this.c).a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList3 = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            p55 a = p55.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList4 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                p55 a2 = p55.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a2.g;
                                if (list == null) {
                                    list = Collections.singletonList(a2);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((p55) it.next()).e != 3) {
                                            p55Var2 = null;
                                        }
                                    } else {
                                        p55Var2 = a2;
                                    }
                                }
                                a.f = p55Var2;
                            }
                            p55Var = a;
                        }
                        p55Var = null;
                    } else {
                        if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                            TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                            if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                                p55Var = new p55(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                            }
                        }
                        p55Var = null;
                    }
                    if (p55Var == null) {
                        mx7.u(context2, i18, vsbVar, p31Var, tL_error3, bool);
                        return;
                    }
                    List<p55> list2 = p55Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(p55Var);
                    }
                    for (p55 p55Var3 : list2) {
                        if (p55Var3.e != 3) {
                            mx7.t(context2, i18, vsbVar, p31Var, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    ihcVar.a(p55Var, Boolean.valueOf(z));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    mx7.t(context2, i18, vsbVar, p31Var, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                    return;
                }
        }
    }

    public al4(phc phcVar, Context context, int i, vsb vsbVar, p31 p31Var, Boolean bool, ihc ihcVar) {
        this.c = phcVar;
        this.g = context;
        this.b = i;
        this.d = vsbVar;
        this.e = p31Var;
        this.f = bool;
        this.h = ihcVar;
    }

    public al4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, m33 m33Var, Context context, c96 c96Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = m33Var;
        this.g = context;
        this.h = c96Var;
        this.b = i;
    }
}
