package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tfa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public sa7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public pv1 J;
    public fda K;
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
    public hd7 V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public String a;
    public ylc a0;
    public String b;
    public ArrayList b0;
    public TLRPC.MessageMedia c;
    public TLRPC.TL_photo d;
    public daf e;
    public qzc f;
    public TLRPC.TL_document g;
    public s0c h;
    public TLRPC.TL_messageMediaPoll i;
    public wq8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public xa7 r;
    public xa7 s;
    public j2d t;
    public boolean u;
    public xa7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static tfa a(long j, String str) {
        return d(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static tfa b(qzc qzcVar, long j, xa7 xa7Var, xa7 xa7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return d(null, null, null, null, null, qzcVar, null, null, null, null, j, null, xa7Var, xa7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }

    public static tfa c(String str, long j, xa7 xa7Var, xa7 xa7Var2, j2d j2dVar, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, sa7 sa7Var, boolean z3) {
        return d(str, null, null, null, null, null, null, null, null, null, j, null, xa7Var, xa7Var2, j2dVar, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, sa7Var, z3, false);
    }

    public static tfa d(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, daf dafVar, qzc qzcVar, TLRPC.TL_document tL_document, s0c s0cVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, xa7 xa7Var, xa7 xa7Var2, j2d j2dVar, boolean z, xa7 xa7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, sa7 sa7Var, boolean z3, boolean z4) {
        ?? obj2 = new Object();
        obj2.a = str;
        obj2.b = str2;
        obj2.c = messageMedia;
        obj2.d = tL_photo;
        obj2.e = dafVar;
        obj2.f = qzcVar;
        obj2.g = tL_document;
        obj2.h = s0cVar;
        obj2.i = tL_messageMediaPoll;
        obj2.m = tL_messageMediaInvoice;
        obj2.p = j;
        obj2.q = str3;
        obj2.r = xa7Var;
        obj2.s = xa7Var2;
        obj2.t = j2dVar;
        obj2.u = z;
        obj2.v = xa7Var3;
        obj2.w = arrayList;
        obj2.x = replyMarkup;
        obj2.y = hashMap;
        obj2.z = z2;
        obj2.A = i;
        obj2.B = i2;
        obj2.C = i3;
        obj2.D = obj;
        obj2.E = sa7Var;
        obj2.F = z3;
        obj2.G = z4;
        return obj2;
    }

    public static tfa e(TLRPC.MessageMedia messageMedia, long j, xa7 xa7Var, xa7 xa7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return d(null, null, messageMedia, null, null, null, null, null, null, null, j, null, xa7Var, xa7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static tfa f(TLRPC.TL_document tL_document, daf dafVar, String str, long j, xa7 xa7Var, xa7 xa7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return d(null, str2, null, null, dafVar, null, tL_document, null, null, null, j, str, xa7Var, xa7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static tfa g(TLRPC.TL_document tL_document, daf dafVar, String str, long j, xa7 xa7Var, xa7 xa7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, sa7 sa7Var, boolean z2) {
        return d(null, str2, null, null, dafVar, null, tL_document, null, null, null, j, str, xa7Var, xa7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, sa7Var, z2, false);
    }
}
