package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
public final class br6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", "video")));
    public final ArrayList a = new ArrayList(0);
    public tn5 b = new tn5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public br6(cjf cjfVar, pl2 pl2Var) {
    }

    public static Map a(e2c e2cVar) {
        boolean z;
        oz ozVar = e2cVar.m;
        int i = ozVar.a;
        if (i > 0) {
            HashMap hashMap = new HashMap(i);
            int i2 = 0;
            while (true) {
                if (i2 < ozVar.a) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    String str = ozVar.c[i2];
                    String str2 = ozVar.b[i2];
                    if (str == null) {
                        str = "";
                    }
                    ?? obj = new Object();
                    if (str2 != null) {
                        obj.a = str2.trim();
                        if (str2.length() != 0) {
                            obj.b = str;
                            obj.c = ozVar;
                            i2++;
                            hashMap.put(obj.a.toLowerCase(Locale.US), obj.b);
                        } else {
                            ih6.i("String must not be empty");
                            return null;
                        }
                    } else {
                        ih6.i("Object must not be null");
                        return null;
                    }
                } else {
                    return DesugarCollections.unmodifiableMap(hashMap);
                }
            }
        } else {
            return Collections.EMPTY_MAP;
        }
    }

    public final void b(java.lang.Appendable r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br6.b(java.lang.Appendable, java.lang.String):void");
    }
}
