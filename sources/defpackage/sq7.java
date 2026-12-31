package defpackage;
public final class sq7 {
    public final long a;
    public final cwc b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public String i;
    public boolean j;
    public boolean k;

    public sq7(cwc cwcVar) {
        long j = npg.b;
        npg.b = 1 + j;
        this.a = j;
        this.b = cwcVar;
        String str = cwcVar.title;
        this.c = str == null ? "" : str;
        String str2 = cwcVar.message;
        this.d = str2 == null ? "" : str2;
        String str3 = cwcVar.button_text;
        this.e = str3 != null ? str3 : "";
        this.f = cwcVar.url;
        this.g = cwcVar.sponsor_info;
        this.h = cwcVar.additional_info;
    }
}
