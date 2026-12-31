package defpackage;
public abstract class pbi {
    public static boolean a(wud wudVar, String str) {
        String str2;
        String str3;
        ocd ocdVar = wudVar.content_url;
        String concat = "https://nft.fragment.com/".concat(str);
        if (ocdVar == null || (str3 = ocdVar.url) == null || !str3.startsWith(concat)) {
            ocd ocdVar2 = wudVar.image;
            String concat2 = "https://nft.fragment.com/".concat(str);
            if (ocdVar2 != null && (str2 = ocdVar2.url) != null && str2.startsWith(concat2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
