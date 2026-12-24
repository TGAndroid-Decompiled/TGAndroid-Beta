package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
public final class nia {
    public int A;
    public int B;
    public int C;
    public Object D;
    public bc7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public ov1 J;
    public zfa K;
    public boolean L;
    public boolean M;
    public ArrayList N;
    public String O;
    public int P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public boolean U;
    public te7 V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public String a;
    public TL_iv.RichMessage a0;
    public String b;
    public ArrayList b0;
    public TLRPC.MessageMedia c;
    public TLRPC.TL_photo d;
    public fsc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public xs8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public fc7 r;
    public fc7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public fc7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static nia a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static nia b(String str, long j, fc7 fc7Var, fc7 fc7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, bc7 bc7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, fc7Var, fc7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, bc7Var, z3, false);
    }

    public static nia c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, fsc fscVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, fc7 fc7Var, fc7 fc7Var2, TLRPC.WebPage webPage, boolean z, fc7 fc7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, bc7 bc7Var, boolean z3, boolean z4) {
        ?? obj2 = new Object();
        obj2.a = str;
        obj2.b = str2;
        obj2.c = messageMedia;
        obj2.d = tL_photo;
        obj2.e = fscVar;
        obj2.f = user;
        obj2.g = tL_document;
        obj2.h = tL_game;
        obj2.i = tL_messageMediaPoll;
        obj2.m = tL_messageMediaInvoice;
        obj2.p = j;
        obj2.q = str3;
        obj2.r = fc7Var;
        obj2.s = fc7Var2;
        obj2.t = webPage;
        obj2.u = z;
        obj2.v = fc7Var3;
        obj2.w = arrayList;
        obj2.x = replyMarkup;
        obj2.y = hashMap;
        obj2.z = z2;
        obj2.A = i;
        obj2.B = i2;
        obj2.C = i3;
        obj2.D = obj;
        obj2.E = bc7Var;
        obj2.F = z3;
        obj2.G = z4;
        return obj2;
    }

    public static nia d(TLRPC.MessageMedia messageMedia, long j, fc7 fc7Var, fc7 fc7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, fc7Var, fc7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static nia e(TLRPC.TL_document tL_document, fsc fscVar, String str, long j, fc7 fc7Var, fc7 fc7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, fscVar, null, tL_document, null, null, null, j, str, fc7Var, fc7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static nia f(TLRPC.TL_document tL_document, fsc fscVar, String str, long j, fc7 fc7Var, fc7 fc7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, bc7 bc7Var, boolean z2) {
        return c(null, str2, null, null, fscVar, null, tL_document, null, null, null, j, str, fc7Var, fc7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, bc7Var, z2, false);
    }

    public static nia g(TLRPC.User user, long j, fc7 fc7Var, fc7 fc7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, fc7Var, fc7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
